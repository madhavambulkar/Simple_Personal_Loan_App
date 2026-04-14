import { Link, Navigate, useLocation } from 'react-router-dom';

export default function LoanResult() {
  const { state } = useLocation();
  const result = state?.result;

  if (!result) {
    return <Navigate to="/dashboard" replace />;
  }

  return (
    <section className="page-section narrow">
      <p className="eyebrow">Result</p>
      <h1>Application {result.status.toLowerCase()}</h1>
      <div className="result-panel">
        <dl>
          <div>
            <dt>Requested amount</dt>
            <dd>{formatCurrency(result.amount)}</dd>
          </div>
          <div>
            <dt>Status</dt>
            <dd><span className={`status ${result.status.toLowerCase()}`}>{result.status}</span></dd>
          </div>
          <div>
            <dt>Interest rate</dt>
            <dd>{result.interestRate}%</dd>
          </div>
          <div>
            <dt>Maximum eligible amount</dt>
            <dd>{formatCurrency(result.maxLoanAmount)}</dd>
          </div>
          <div>
            <dt>EMI</dt>
            <dd>{result.emiDetails ? formatCurrency(result.emiDetails.emiAmount) : 'Not available'}</dd>
          </div>
        </dl>
        <Link className="primary-btn" to="/dashboard">Back to dashboard</Link>
      </div>
    </section>
  );
}

function formatCurrency(value) {
  return new Intl.NumberFormat('en-IN', { style: 'currency', currency: 'INR', maximumFractionDigits: 0 }).format(value);
}
