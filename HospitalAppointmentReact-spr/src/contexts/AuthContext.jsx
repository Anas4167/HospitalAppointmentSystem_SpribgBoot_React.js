import { createContext, useEffect, useState } from "react";
import authService from "../services/authService";
import { getToken, setToken, removeToken } from "../utils/token";
import { getUserRole } from "../utils/jwt";

export const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
  const [token, setUserToken] = useState(null);
  const [user, setUser] = useState(null);
  const [role, setRole] = useState(null);
  const [loading, setLoading] = useState(true);


  
 const getUserFromToken = (jwt) => {

    if (!jwt) {
        return null;
    }

    try {

        const payload = JSON.parse(
            atob(jwt.split(".")[1])
        );


        return {
            userId: payload.userId,
            email: payload.sub,
            role: payload.role,
        };


    } catch(error){

        console.error("Invalid JWT token:", error);

        removeToken();

        return null;
    }
};

  // Load user when app starts
  useEffect(() => {
    const savedToken = getToken();

    if (savedToken) {

    const userData = getUserFromToken(savedToken);


    if(userData){

        setUserToken(savedToken);
        setUser(userData);
        setRole(userData.role);

    }

}

    setLoading(false);
  }, []);

  // Login
  // const login = async (email, password) => {
  //   const response = await authService.login({
  //     email,
  //     password,
  //   });

  //   const jwt = response.data.token;

  //   setToken(jwt);
  //   setUserToken(jwt);

  //   const userData = getUserFromToken(jwt);

  //   setUser(userData);
  //   setRole(userData.role);

  //   localStorage.setItem("user", JSON.stringify(userData));

  //   return response;
  // };

  const login = async (email, password) => {

    const response = await authService.login({
        email,
        password,
    });


    console.log("LOGIN RESPONSE:", response);


    const jwt = response.data.token;


    console.log("TOKEN RECEIVED:", jwt);


    setToken(jwt);


    console.log(
        "TOKEN AFTER SAVE:",
        localStorage.getItem("token")
    );


    setUserToken(jwt);


    const userData = getUserFromToken(jwt);

    setUser(userData);
    setRole(userData.role);

    localStorage.setItem(
        "user",
        JSON.stringify(userData)
    );

    return response;
};

  // Register
  const register = async (userData) => {
    return await authService.register(userData);
  };

  // Logout
  const logout = () => {
    removeToken();

    localStorage.removeItem("user");

    setUserToken(null);
    setUser(null);
    setRole(null);
  };

  return (
    <AuthContext.Provider
      value={{
        token,
        user,
        role,
        loading,
        login,
        register,
        logout,
        isAuthenticated: !!token,
      }}
    >
      {children}
    </AuthContext.Provider>
  );
};