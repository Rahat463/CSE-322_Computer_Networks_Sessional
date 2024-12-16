# CSE 322 — Computer Networks Sessional

Assignments for the **CSE 322 (Computer Networks Sessional)** course at the
Department of Computer Science and Engineering, **Bangladesh University of
Engineering and Technology (BUET)**.

- **Term:** Level-3, Term-2 (September – December 2024)
- **Student ID:** 2005048

> These assignments were completed and submitted on Moodle during the original
> course timeline (Sep–Dec 2024). They are being archived here afterwards; the
> commit dates are set to reflect the original submission deadlines.

## Assignments

| # | Topic | Stack | Original Deadline |
|---|-------|-------|-------------------|
| [1](Assignment-1-HTTP-File-Server/) | Multithreaded HTTP File Server & Upload Client | Java (raw socket programming) | 13 Sep 2024 |
| [2](Assignment-2-NS3-AODV-Routing/) | AODV / R-AODV routing in MANETs | NS-3 (C++) | 25 Nov 2024 |
| [3](Assignment-3-NS3-Transport-Layer/) | TCP congestion-control variants comparison & a tweak | NS-3 (C++) | 17 Dec 2024 |

Each assignment folder contains:

- `spec/` — the original problem specification (PDF).
- `src/` or `code/` — my submitted source code.
- `report/` — the report with plots and analysis (for the NS-3 assignments).
- `README.md` — a summary of the task, my approach, and how to run it.

## Repository Layout

```
CSE-322_Computer_Networks_Sessional/
├── Assignment-1-HTTP-File-Server/
├── Assignment-2-NS3-AODV-Routing/
└── Assignment-3-NS3-Transport-Layer/
```

## Notes

- The NS-3 assignments contain only the **modified / added files**, not a full
  copy of NS-3. Each `code/` folder includes a `relative_path.txt` mapping every
  file to its location inside an `ns-3-dev` tree. See the per-assignment READMEs
  for build/run instructions.
- The work was tested on **NS-3 (ns-3-dev)** and **Java (JDK 8+)** respectively.

## Related Sessional Repositories

Other BUET CSE sessional coursework:

- [CSE 314 — Operating Systems](https://github.com/Rahat463/CSE-314_Operating_System_Sessional)
- [CSE 318 — Artificial Intelligence](https://github.com/Rahat463/CSE-318_Artificial-Intelligence-Sessional)
- [CSE 410 — Computer Graphics](https://github.com/Rahat463/CSE-410_Computer-Graphics-Sessional)

## Academic Integrity

This code is published **after** the course concluded, for archival and
portfolio purposes only. If you are currently taking CSE 322, please do not copy
— plagiarism carries a straight negative-100% penalty per the course policy.
