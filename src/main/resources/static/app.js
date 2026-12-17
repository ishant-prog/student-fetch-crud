const API = '/api/students';
const form = document.querySelector('#student-form');
const table = document.querySelector('#items');
const feedback = document.querySelector('#feedback');
const addButton = document.querySelector('#add-button');
const refresh = document.querySelector('#refresh');
let busy = false;
function showFeedback(message, error = false) {
    feedback.textContent = message;
    feedback.classList.toggle('error', error);
}
async function request(url, options = {}) {
    const response = await fetch(url, options);
    if (response.status === 204) return null;
    const text = await response.text();
    let data;
    try { data = JSON.parse(text); } catch { data = null; }
    if (!response.ok) {
        const errors = data?.errors;
        const details = errors && typeof errors === 'object' ? Object.values(errors).join('; ') : '';
        throw new Error(details || data?.message || `Request failed (${response.status})`);
    }
    if (data === null) throw new Error('Unexpected server response');
    return data;
}
function renderItems(items) {
    table.replaceChildren();
    document.querySelector('#count').textContent = `(${items.length})`;
    if (!items.length) {
        const row = table.insertRow(); const cell = row.insertCell();
        cell.colSpan = 5; cell.textContent = 'No students yet. Add one above.';
    }
    for (const item of items) {
        const row = table.insertRow();
        for (const value of [item.id, item.name, item.email, item.course]) row.insertCell().textContent = value;
        const button = document.createElement('button');
        button.type = 'button'; button.className = 'delete'; button.textContent = 'Delete';
        button.addEventListener('click', () => deleteItem(item.id));
        row.insertCell().append(button);
    }
}
async function loadItems() {
    const items = await request(API);
    renderItems(items);
}
async function runOperation(operation) {
    if (busy) return;
    busy = true; addButton.disabled = true; refresh.disabled = true;
    try { await operation(); } catch (error) { showFeedback(error.message, true); }
    finally { busy = false; addButton.disabled = false; refresh.disabled = false; }
}
async function refreshAfterChange(message) {
    try { await loadItems(); showFeedback(message); }
    catch (error) { showFeedback(`${message} Table refresh failed: ${error.message}. Click Refresh.`, true); }
}
async function addItem(event) {
    event.preventDefault();
    await runOperation(async () => {
        const item = Object.fromEntries(new FormData(form));
        await request(API, {method:'POST', headers:{'Content-Type':'application/json'}, body:JSON.stringify(item)});
        form.reset();
        await refreshAfterChange('Student added successfully.');
    });
}
async function deleteItem(id) {
    if (busy || !window.confirm('Delete this student?')) return;
    await runOperation(async () => {
        await request(`${API}/${encodeURIComponent(id)}`, {method:'DELETE'});
        await refreshAfterChange('Student deleted successfully.');
    });
}
form.addEventListener('submit', addItem);
refresh.addEventListener('click', () => runOperation(async () => { await loadItems(); showFeedback('Records refreshed.'); }));
runOperation(loadItems);
