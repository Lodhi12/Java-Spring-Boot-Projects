import { Link } from "react-router-dom";
import { assets } from "../../assets/assets";

interface SidebarProps {
  sidebarVisible: boolean;
}

const Sidebar = ({ sidebarVisible }: SidebarProps) => {
  return (
    <div
      className={`border-end bg-white ${sidebarVisible ? "" : "d-none"}`}
      id="sidebar-wrapper"
    >
      <div className="sidebar-heading border-bottom bg-light">
        <img src={assets.logo} alt="" height={32} width={32} />
      </div>
      <div className="list-group list-group-flush">
        <Link
          className="list-group-item list-group-item-action list-group-item-light p-3"
          to="/add"
        >
          Add Food
        </Link>
        <Link
          className="list-group-item list-group-item-action list-group-item-light p-3"
          to="/list"
        >
          List Food
        </Link>
        <Link
          className="list-group-item list-group-item-action list-group-item-light p-3"
          to="/orders"
        >
          Orders
        </Link>
      </div>
    </div>
  );
};

export default Sidebar;
