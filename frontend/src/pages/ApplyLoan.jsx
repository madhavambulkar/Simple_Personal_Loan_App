import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../api/client.js';

const initialForm = {
  amount: '',
  tenure: '',
  income: '',
  existingLoans: '0',
  latePayments: '0',
  employmentType: 'SALARIED',
};

export default function ApplyLoan() {
  const [form, setForm] = useState(initialForm);
  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  function updateField(event) {
    setForm({ ...form, [event.target.name]: event.target.value });
  }

  async function handleSubmit(event) {
    event.preventDefault();
    setError('');
    setLoading(true);
    try {
      const payload = {
        ...form,
        amount: Number(form.amount),
        tenure: Number(form.tenure),
        income: Number(form.income),
        existingLoans: Number(form.existingLoans),
        latePayments: Number(form.latePayments),
      };
      const { data } = await api.post('/loans/apply', payload);
      navigate('/result', { state: { result: data } });
    } catch (err) {
      setError(err.response?.data?.message || 'Unable to submit application');
    } finally {
      setLoading(false);
    }
  }

  return (
    <section className="page-section narrow">
      <p className="eyebrow">Apply</p>
      <h1>New loan application</h1>
      <form className="form-panel full" onSubmit={handleSubmit}>
        <label>
          Requested amount
          <input type="number" name="amount" min="1" value={form.amount} onChange={updateField} required />
        </label>
        <label>
          Tenure in months
          <input type="number" name="tenure" min="1" value={form.tenure} onChange={updateField} required />
        </label>
        <label>
          Monthly income
          <input type="number" name="income" min="0" value={form.income} onChange={updateField} required />
        </label>
        <label>
          Existing loans
          <input type="number" name="existingLoans" min="0" value={form.existingLoans} onChange={updateField} required />
        </label>
        <label>
          Late payments
          <input type="number" name="latePayments" min="0" value={form.latePayments} onChange={updateField} required />
        </label>
        <label>
          Employment type
          <select name="employmentType" value={form.employmentType} onChange={updateField}>
            <option value="SALARIED">Salaried</option>
            <option value="SELF_EMPLOYED">Self employed</option>
          </select>
        </label>
        {error && <p className="error">{error}</p>}
        <button className="primary-btn" disabled={loading} type="submit">
          {loading ? 'Checking eligibility...' : 'Submit application'}
        </button>
      </form>
    </section>
  );
}
