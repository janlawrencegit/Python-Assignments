# RSPIS — Module 1: Application Phase Scope

**Status:** Draft — awaiting your filled checkboxes  
**Phase:** 2 (Application) · **Modules:** 1–4 below

Use `[x]` to select. Add notes under **Others** where needed.

---

## Confirmed scope (your input)

- [x] Full RSPIS has **7 phases** (see [Phase Overview](./RSPIS-Phase-Overview.md))
- [x] **Start with Application phase**
- [x] Initial build = **4 modules:**
  - [x] Module 1 — PRF
  - [x] Module 2 — Get data from Google Sheet (from external website)
  - [x] Module 3 — HR Viewing
  - [x] Module 4 — Viewing of Applicants

---

## Module 1 — PRF (Position Requisition Form)

### M1.1 PRF actions in this slice
- [ ] Create new PRF
- [ ] Edit PRF (draft only)
- [ ] Submit PRF for approval
- [ ] Approve / reject PRF
- [ ] View PRF list
- [ ] View PRF detail
- [ ] Link PRF to vacancy (create vacancy from approved PRF)
- [ ] Other: _______________________________

### M1.2 PRF fields (check all required for v1)
- [ ] Position title
- [ ] Position level / salary grade
- [ ] Item / plantilla number
- [ ] Office / unit / division
- [ ] Location
- [ ] Tenure (permanent / contractual / COS / JO)
- [ ] Number of vacancies
- [ ] Qualification requirements (education)
- [ ] Qualification requirements (experience)
- [ ] Qualification requirements (eligibility / CSC)
- [ ] Qualification requirements (training)
- [ ] Justification / purpose of hiring
- [ ] Requesting official / supervisor
- [ ] Attachments (e.g. approved staff pattern)
- [ ] Other: _______________________________

### M1.3 PRF approval workflow
- [ ] Single approver
- [ ] Multi-level approval (list roles): _______________________________
- [ ] No approval in v1 — HR creates PRF as approved
- [ ] Other: _______________________________

### M1.4 PRF statuses
- [ ] Draft
- [ ] Pending approval
- [ ] Approved
- [ ] Rejected
- [ ] Cancelled
- [ ] Other: _______________________________

---

## Module 2 — Google Sheet import (external website)

> Applicants apply on the **external career website**; data lands in **Google Sheet**. RSPIS pulls from that sheet.

### M2.1 Import behavior
- [ ] Manual import (HR clicks "Sync now")
- [ ] Scheduled auto-sync (interval: _____________)
- [ ] Real-time / webhook (if available)
- [ ] One-time initial load only
- [ ] Other: _______________________________

### M2.2 Linking imported rows
- [ ] Match to vacancy by job title
- [ ] Match to vacancy by vacancy ID / code in sheet
- [ ] Match to PRF reference number in sheet
- [ ] HR manually assigns row to vacancy after import
- [ ] Other: _______________________________

### M2.3 On import, RSPIS should
- [ ] Create applicant record (new person)
- [ ] Create application record (link to vacancy)
- [ ] Store raw sheet row for audit
- [ ] Download / link document URLs from sheet
- [ ] Detect duplicate applicant (same email / name)
- [ ] Skip duplicate applications (same person + same vacancy)
- [ ] Other: _______________________________

### M2.4 Google Sheet — please provide
- [ ] Sheet URL or ID: _______________________________
- [ ] Sample column list (or attach screenshot):
```
Column A: _____________
Column B: _____________
Column C: _____________
(add rows as needed)
```
- [ ] Which columns map to applicant profile vs application vs documents?
- [ ] Other: _______________________________

### M2.5 External website (reference)
- [ ] `https://fo4b.dswd.gov.ph/career-opportunities/`
- [ ] Different URL: _______________________________
- [ ] RSPIS does not integrate with website — sheet only
- [ ] Other: _______________________________

---

## Module 3 — HR Viewing

### M3.1 Who is "HR" in this module?
- [ ] Recruitment / placement unit staff
- [ ] HR division staff
- [ ] Selection unit
- [ ] Admin only
- [ ] Other: _______________________________

### M3.2 HR can view (check all)
- [ ] List of all PRFs
- [ ] List of all vacancies
- [ ] List of all applications (all vacancies)
- [ ] Applications filtered by vacancy
- [ ] Applications filtered by status
- [ ] Applicant profile detail
- [ ] Documents attached to application
- [ ] Import log / sync history (Google Sheet)
- [ ] Other: _______________________________

### M3.3 HR can do in this slice (actions)
- [ ] View only (no edits)
- [ ] Edit applicant data
- [ ] Edit application data
- [ ] Change application status (e.g. Received, Under review)
- [ ] Mark qualified / not qualified
- [ ] Add internal notes / comments
- [ ] Assign application to HR staff
- [ ] Export list to Excel / CSV
- [ ] Trigger Google Sheet sync
- [ ] Other: _______________________________

### M3.4 Application statuses for this slice (before Screening phase)
- [ ] Received / New
- [ ] Under review
- [ ] Qualified
- [ ] Not qualified
- [ ] Incomplete (missing documents)
- [ ] Official status list to be provided
- [ ] Other: _______________________________

---

## Module 4 — Viewing of Applicants

> **Clarify:** Who uses this module?

### M4.1 Primary user for "Viewing of Applicants"
- [ ] **Applicant** (job seeker views own application / status)
- [ ] **HR** (view applicant list — separate from Module 3)
- [ ] **Supervisor / requesting unit** (view applicants for their PRF)
- [ ] **Selection Authority** (read-only pipeline)
- [ ] Other: _______________________________

### M4.2 If applicant-facing portal
- [ ] View application status by reference number + email (no login)
- [ ] Login required (SSO / LDAP)
- [ ] Login required (applicant account: email + password)
- [ ] View all my applications
- [ ] View documents submitted
- [ ] Upload additional documents
- [ ] Receive email when status changes
- [ ] Other: _______________________________

### M4.3 If HR / internal viewing (Module 4 distinct from Module 3)
- [ ] Read-only applicant directory (master list of people)
- [ ] Search by name, email, vacancy
- [ ] View applicant history across multiple applications
- [ ] Other: _______________________________

### M4.4 Applicant profile fields visible in this slice
- [ ] Name
- [ ] Contact (email, phone)
- [ ] Address
- [ ] Education summary
- [ ] Work experience summary
- [ ] Eligibility (CSC)
- [ ] Full PDS fields
- [ ] Submitted documents list
- [ ] Application status per vacancy
- [ ] Other: _______________________________

---

## Cross-module (Application slice)

### Authentication (confirmed: SSO / LDAP for staff)
- [ ] Internal staff: SSO / LDAP only
- [ ] Applicants: no login in this slice
- [ ] Applicants: separate login
- [ ] Applicants: same SSO / LDAP
- [ ] Other: _______________________________

### Vacancy in this slice
- [ ] Create vacancy from approved PRF inside RSPIS
- [ ] Vacancy exists only as reference (published externally; not managed in RSPIS yet)
- [ ] Other: _______________________________

### Notifications in this slice
- [ ] None in v1
- [ ] Email to applicant on status change
- [ ] Email to HR on new import
- [ ] Other: _______________________________

### Out of scope for this slice (confirm)
- [ ] Screening & pre-selection (Phase 3)
- [ ] Assessment (Phase 4)
- [ ] Interview (Phase 5)
- [ ] References & background check (Phase 6)
- [ ] Job offer & appointment (Phase 7)
- [ ] NEOP
- [ ] Replace external career website
- [ ] Other: _______________________________

---

## Technical (for when we build — no assumption)

- [ ] Python — framework: _____________
- [ ] .NET
- [ ] Other stack: _____________
- [ ] Database: _____________
- [ ] Deployment: _____________

---

## Attachments needed from you

| Item | Have? | Notes |
|------|:-----:|-------|
| Blank PRF form / sample | [ ] | |
| Google Sheet column layout | [ ] | |
| Sample anonymized sheet export | [ ] | |
| List of HR user roles | [ ] | |
| SSO / LDAP technical contact or spec | [ ] | |
| Other: _________________________ | [ ] | |

---

## Return filled form

Edit this file with `[x]` checks, or paste completed sections in chat.  
After you fill this, we lock Module 1–4 scope and proceed to data model + implementation plan.
