import { useEffect, useState } from "react";
import {
  Search,
  Mail,
  Phone,
  User,
  MapPin,
  MessageSquare,
} from "lucide-react";
import Swal from "sweetalert2";
import ContactServices from "../../services/Contact";


const Contacts = () => {
  const [contacts, setContacts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [search, setSearch] = useState("");


  // Load Contacts

  const loadContacts = async () => {
    setLoading(true);

    try {
      const response = await ContactServices.getAllContacts();

      console.log(response.data);

      setContacts(response.data.data || []);
    } catch (error) {
      console.error(error);

      Swal.fire(
        "Error",
        error.response?.data?.message ||
          "Unable to load contacts",
        "error"
      );

      setContacts([]);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadContacts();
  }, []);


  // Filter

  const filtered = contacts.filter((contact) => {
    const value = search.toLowerCase();

    return (
      contact.name?.toLowerCase().includes(value) ||
      contact.email?.toLowerCase().includes(value) ||
      contact.phoneNumber?.toLowerCase().includes(value) ||
      contact.address?.toLowerCase().includes(value) ||
      contact.question?.toLowerCase().includes(value)
    );
  });

  return (
    <div className="space-y-6">

      {/* Header */}

      <div>

        <h1 className="text-3xl font-bold text-gray-900 dark:text-white">
          Contact Messages
        </h1>

        <p className="text-gray-500 dark:text-gray-400">
          Messages submitted by visitors.
        </p>

      </div>

      {/* Search */}

      <div className="relative">

        <Search
          size={18}
          className="absolute left-4 top-1/2 -translate-y-1/2 text-gray-400"
        />

        <input
          type="text"
          placeholder="Search by name, email or question..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
          className="w-full rounded-xl border border-gray-300 bg-white py-3 pl-11 pr-4 outline-none transition focus:border-blue-500 focus:ring-2 focus:ring-blue-200 dark:border-gray-700 dark:bg-gray-900 dark:text-white"
        />

      </div>

      {/* Contacts Table */}

      <div className="overflow-x-auto rounded-2xl border bg-white dark:bg-gray-900 dark:border-gray-700">

        <table className="w-full text-sm">

          <thead className="bg-gray-100 dark:bg-gray-800">

            <tr>

              <th className="p-4 text-left">ID</th>

              <th className="p-4 text-left">
                <div className="flex items-center gap-2">
                  <User size={16} />
                  Name
                </div>
              </th>

              <th className="p-4 text-left">
                <div className="flex items-center gap-2">
                  <Mail size={16} />
                  Email
                </div>
              </th>

              <th className="p-4 text-left">
                <div className="flex items-center gap-2">
                  <Phone size={16} />
                  Phone
                </div>
              </th>

              <th className="p-4 text-left">
                <div className="flex items-center gap-2">
                  <MapPin size={16} />
                  Address
                </div>
              </th>

              <th className="p-4 text-left">
                <div className="flex items-center gap-2">
                  <MessageSquare size={16} />
                  Question
                </div>
              </th>

              <th className="p-4 text-left">
                Date
              </th>

            </tr>

          </thead>

          <tbody>

            {loading ? (

              <tr>

                <td
                  colSpan="7"
                  className="text-center p-10"
                >
                  Loading contacts...
                </td>

              </tr>

            ) : filtered.length === 0 ? (

              <tr>

                <td
                  colSpan="7"
                  className="text-center p-10"
                >
                  No contact messages found.
                </td>

              </tr>

            ) : (

              filtered.map((contact) => (

                <tr
                  key={contact.contactId}
                  className="border-t dark:border-gray-700 hover:bg-gray-50 dark:hover:bg-gray-800 transition"
                >

                  <td className="p-4">
                    #{contact.contactId}
                  </td>

                  <td className="p-4 font-semibold">
                    {contact.name}
                  </td>

                  <td className="p-4">
                    {contact.email}
                  </td>

                  <td className="p-4">
                    {contact.phoneNumber}
                  </td>

                  <td className="p-4">
                    {contact.address}
                  </td>

                  <td className="p-4 max-w-sm whitespace-normal">
                    {contact.question}
                  </td>

                  <td className="p-4">
                    {new Date(contact.createdDate).toLocaleDateString()}
                    <div className="text-xs text-gray-500">
                      {new Date(contact.createdDate).toLocaleTimeString()}
                    </div>
                  </td>

                </tr>

              ))

            )}

          </tbody>

        </table>

      </div>

    </div>
  );
};

export default Contacts;