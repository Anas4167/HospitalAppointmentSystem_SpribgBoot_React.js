export const getUserRole = (token) => {
  if (!token) return null;

  try {
    const payload = JSON.parse(atob(token.split(".")[1]));

    return payload.role;
  } catch (error) {
    console.error("JWT ERROR:", error);
    return null;
  }
};