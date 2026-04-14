import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import api from '../api/client.js';

export default function Dashboard() {
  const [loans, setLoans] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState('');

  useEffect(() => {
    async function loadDashboard() {
      try {
        const { data } = await api.get('/loans/dashboard');
        setLoans(data.loans);
      } catch (err) {
        setError(err.response?.data?.message || 'Unable to load dashboard');
      } finally {
        setLoading(false);
      }
    }
    loadDashboard();
  }, []);

  const activeLoans = loans.filter((loan) => loan.status === 'APPROVED');

  return (
    <section className="page-section">
      <div className="section-header">
        <div>
          <p className="eyebrow">Dashboard</p>
          <h1>Your loan activity</h1>
        </div>
        <Link className="primary-btn" to="/apply">Apply for loan</Link>
      </div>

      <div className="summary-grid">
        <article>
          <span>Active loans</span>
          <strong>{activeLoans.length}</strong>
        </article>
        <article>
          <span>Total applications</span>
          <strong>{loans.length}</strong>
        </article>
        <article>
          <span>Monthly EMI</span>
          <strong>{formatCurrency(activeLoans.reduce((sum, loan) => sum + (loan.emiDetails?.emiAmount || 0), 0))}</strong>
        </article>
      </div>

      {loading && <p>Loading dashboard...</p>}
      {error && <p className="error">{error}</p>}
      {!loading && loans.length === 0 && <p>No applications yet. Start with a new loan request.</p>}

      <div className="loan-list">
        {loans.map((loan) => (
          <article className="loan-card" key={loan.id}>
            <div>
              <h2>{formatCurrency(loan.amount)}</h2>
              <p>{loan.tenure} months at {loan.interestRate}%</p>
            </div>
            <span className={`status ${loan.status.toLowerCase()}`}>{loan.status}</span>
            <dl>
              <div>
                <dt>Max eligible</dt>
                <dd>{formatCurrency(loan.maxLoanAmount)}</dd>
              </div>
              <div>
                <dt>EMI</dt>
                <dd>{loan.emiDetails ? formatCurrency(loan.emiDetails.emiAmount) : 'Not available'}</dd>
              </div>
            </dl>
          </article>
        ))}
      </div>
    </section>
  );
}

function formatCurrency(value) {
  return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(value);
}
