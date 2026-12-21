import { useState, useEffect } from "react";

function UseEffect() {

  // Store employee records
  const [employees, setEmployees] = useState([]);

  // Store loading status
  const [loading, setLoading] = useState(true);

  // Store error message
  const [error, setError] = useState("");

  // Execute API call when component loads
  useEffect(() => {

    // Create an async function
    const fetchEmployees = async () => {

      try {
// await fetch(URL) waits for the server's HTTP response.
        const response = await fetch(
          "https://jsonplaceholder.typicode.com/users"
        );

        if (!response.ok) {
          throw new Error("Failed to fetch employee records");
        }

        // await response.json() waits for the response body to be read and converted into JavaScript data.
        const data = await response.json();

        // Update employee state
        setEmployees(data);

      } catch (err) {

        setError(err.message);

      } finally {

        setLoading(false);

      }
    };

    fetchEmployees();

  }, []);

  return (

    <div className="container mt-5">

      <h1 className="text-primary">
        Employee Dashboard
      </h1>

      {/* Loading message */}
      {loading && <h4>Loading employees...</h4>}

      {/* Error message */}
      {error && <p className="text-danger">{error}</p>}

      {/* Employee Table */}
      {!loading && !error && (

        <table className="table table-bordered table-striped mt-4">

          <thead className="table-dark">
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Email</th>
              <th>City</th>
            </tr>
          </thead>

          <tbody>

            {employees.map((emp) => (

              <tr key={emp.id}>

                <td>{emp.id}</td>

                <td>{emp.name}</td>

                <td>{emp.email}</td>

                <td>{emp.address.city}</td>

              </tr>

            ))}

          </tbody>

        </table>

      )}

    </div>
  );
}

export default UseEffect;