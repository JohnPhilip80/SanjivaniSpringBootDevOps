# Value stream: releasing the "Reserve a book " feature

| Step | Team | Work time (hours) | Waiting time (hours) |
|---|---|---|---|
| Write code | Development | 16 | 0 |
| Merge code by hand | Development | 4 | 24 |
| Manual testing | Testing | 8 | 48 |
| Approval meeting | Management | 1 | 40 |
| Manual installation | Operations | 3 | 24 |
| **Total** | | **32** | **136** |

- Total lead time = 32 + 136 = **168 hours (7 days)**
- Flow efficiency = 32 / 168 = **19%**
- Biggest delay: waiting for manual testing (48 hours)
## What DevOps would change

1. Merge small changes every day, so merging by hand disappears.
2. Run automated tests on every commit, so nobody waits for testing.
3. Deploy with a script or pipeline, so installation takes minutes.
