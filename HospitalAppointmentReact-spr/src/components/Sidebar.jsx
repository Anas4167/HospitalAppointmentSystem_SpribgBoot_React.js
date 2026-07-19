import { NavLink, useNavigate } from "react-router-dom";
import {
  ChevronLeft,
  ChevronRight,
  X,
  Stethoscope,
  LogOut,
} from "lucide-react";

import useAuth from "../hooks/useAuth";
import { ROLE_COLORS, getNavItemsForRole } from "../constants/roles";


const Sidebar = ({
  isOpen,
  isCollapsed,
  onClose,
  onToggleCollapse,
}) => {

  const navigate = useNavigate();

  const {
    user,
    role,
    logout,
  } = useAuth();


  const navItems = getNavItemsForRole(role);
  


  const initials = user?.email
    ? user.email.substring(0, 2).toUpperCase()
    : "US";


  const displayName =
    user?.fullName ||
    user?.name ||
    user?.email?.split("@")[0] ||
    "User";


  const handleLogout = () => {
    logout();
    navigate("/login");
  };


  return (

    <aside
      className={`
        fixed
        inset-y-0
        left-0
        z-40
        flex
        flex-col
        border-r
        border-border
        bg-background
        shadow-xl
        transition-all
        duration-300

        ${isCollapsed ? "w-20" : "w-64"}

        ${
          isOpen
            ? "translate-x-0"
            : "-translate-x-full"
        }

        lg:translate-x-0
      `}
    >


      {/* Header */}

      <div
        className="
          flex
          h-16
          items-center
          justify-between
          border-b
          border-border
          px-4
        "
      >

        <div
          className={`
            flex
            items-center
            gap-3
            ${isCollapsed ? "mx-auto" : ""}
          `}
        >

          <div
            className="
              flex
              h-10
              w-10
              items-center
              justify-center
              rounded-xl
              bg-blue-600
              text-white
            "
          >
            <Stethoscope className="h-5 w-5" />
          </div>


          {!isCollapsed && (

            <div>

              <h1
                className="
                  text-sm
                  font-bold
                  text-blue-600
                  dark:text-blue-400
                "
              >
                HospitalCare
              </h1>


              <p
                className="
                  text-[10px]
                  uppercase
                  tracking-wider
                  text-muted-foreground
                "
              >
                Healthcare Portal
              </p>

            </div>

          )}

        </div>



        <button
          onClick={onClose}
          className="
            rounded-lg
            p-2
            hover:bg-accent
            lg:hidden
          "
        >
          <X className="h-5 w-5" />
        </button>


      </div>





      {/* Navigation */}

      <nav
        className="
          flex-1
          space-y-2
          overflow-y-auto
          px-3
          py-5
        "
      >

        {navItems.map((item) => {

          const Icon = item.icon;


          return (

            <NavLink

              key={item.path}

              to={item.path}

              onClick={onClose}

              title={
                isCollapsed
                  ? item.label
                  : undefined
              }


              className={({isActive}) => `

                flex
                items-center
                gap-3
                rounded-xl
                px-3
                py-2.5
                text-sm
                font-semibold
                transition-all


                ${
                  isActive
                    ? "bg-blue-600 text-white shadow-md"
                    : "text-foreground hover:bg-blue-50 hover:text-blue-600 dark:hover:bg-blue-900/20 dark:hover:text-blue-400"
                }


                ${
                  isCollapsed
                    ? "justify-center px-2"
                    : ""
                }

              `}

            >

              <Icon className="h-5 w-5 shrink-0" />


              {!isCollapsed && (

                <span>
                  {item.label}
                </span>

              )}


            </NavLink>

          );

        })}


      </nav>






      {/* User Profile */}

      {user && (

        <div
          className="
            border-t
            border-border
            bg-muted/30
            p-4
          "
        >

          <div
            className={`
              flex
              items-center
              gap-3
              ${isCollapsed ? "justify-center" : ""}
            `}
          >

            <div
              className="
                flex
                h-10
                w-10
                items-center
                justify-center
                rounded-xl
                bg-blue-600
                text-sm
                font-bold
                text-white
              "
            >

              {initials}

            </div>



            {!isCollapsed && (

              <div
                className="
                  min-w-0
                  flex-1
                "
              >

                <p
                  className="
                    truncate
                    text-sm
                    font-semibold
                  "
                >

                  {displayName}

                </p>


                <p
                  className="
                    text-xs
                    uppercase
                    text-muted-foreground
                  "
                >

                  {role}

                </p>

              </div>

            )}

          </div>





          {!isCollapsed && (

            <div
              className="
                mt-3
                flex
                items-center
                justify-between
              "
            >

              <span
                className={`
                  rounded-full
                  border
                  px-3
                  py-1
                  text-xs
                  font-semibold

                  ${
                    ROLE_COLORS[role] ||
                    "bg-gray-100 text-gray-700"
                  }
                `}
              >

                {role}

              </span>



              <button
                onClick={handleLogout}
                className="
                  rounded-lg
                  p-2
                  text-red-600
                  hover:bg-red-100
                  dark:hover:bg-red-900/30
                "
                title="Logout"
              >

                <LogOut className="h-4 w-4" />

              </button>


            </div>

          )}

        </div>

      )}






      {/* Collapse Button */}

      <div
        className="
          hidden
          border-t
          border-border
          p-3
          lg:block
        "
      >

        <button
          onClick={onToggleCollapse}
          className="
            flex
            w-full
            justify-center
            rounded-xl
            p-2
            hover:bg-accent
          "
        >

          {
            isCollapsed
              ? <ChevronRight className="h-5 w-5" />
              : <ChevronLeft className="h-5 w-5" />
          }

        </button>


      </div>



    </aside>

  );
};


export default Sidebar;