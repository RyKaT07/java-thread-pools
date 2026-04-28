# Profiling Guide — VisualVM

## Setup

VisualVM ships with most JDK distributions; otherwise install standalone:

```bash
brew install --cask visualvm   # macOS
# or download from https://visualvm.github.io/
```

## Measurement protocol

For **each** version (classical and pool):

1. Start the application:
   ```bash
   java SquaresWrapper classical   # or: pool
   ```
2. Open VisualVM. Locate `SquaresWrapper` PID in the left sidebar (Local).
3. Double-click → opens application tab.
4. Let the animation run for **30 s warm-up** (JIT, GC settle).
5. Record **60 s steady state** with these tabs:
   - **Monitor** — CPU usage, heap usage, threads count
   - **Threads** — state timeline (screenshot at end)
   - **Sampler → CPU** — start sampling at 30 s, stop at 90 s, snapshot
6. Save snapshots / screenshots.

## Metrics to capture

| Metric                     | Source                  |
|----------------------------|-------------------------|
| Total threads              | Monitor → Threads count |
| RUNNABLE %                 | Threads tab timeline    |
| TIMED_WAITING %            | Threads tab timeline    |
| BLOCKED %                  | Threads tab timeline    |
| CPU usage avg              | Monitor → CPU graph     |
| Heap usage avg             | Monitor → Heap graph    |
| Hottest method (self-time) | Sampler → CPU snapshot  |

## Expected results (hypothesis)

| Property                | Classical (N=300) | Pool (k=4, N=300) |
|-------------------------|-------------------|-------------------|
| Live JVM threads        | ~300 + system     | ~4 + system       |
| Dominant state          | TIMED_WAITING     | mix RUNNABLE / TIMED_WAITING |
| BLOCKED contention      | High              | Low to moderate   |
| Heap (Thread stacks)    | Higher (~300 MB+) | Lower             |
| CPU avg                 | Similar           | Similar           |
| Throughput per CPU%     | Lower             | Higher            |

## Discussion points

- Why classical has higher BLOCKED — 300 threads contend for one Screen lock.
- Why pool keeps threads RUNNABLE — fewer workers, less contention.
- Why CPU% is comparable — same total work, cadence matched at 30 ms.
- Cost of `Thread` object — default ~1 MB stack each.
- Trade-off: pool is bounded; classical scales 1:1 with workload.
