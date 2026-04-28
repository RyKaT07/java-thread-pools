# Project 1 — Thread Pools vs Classical Threads

Comparative study of high-level concurrency (`ExecutorService` thread pool) versus classical `Runnable` + `Thread` approach. Animation of N bouncing squares — each square moved by a thread (classical) or scheduled task (pool).

Course: Programowanie Współbieżne w języku JAVA (PWwJJ), Semester 6.

## Structure

```
src/
  SquareScreen.java        # Canvas + offscreen buffer, synchronized drawSquare
  SquareScreenUnsafe.java  # Same Screen without synchronization (race demo)
  SquareScreenLock.java    # Same Screen with ReentrantLock instead of synchronized
  SquaresClassical.java    # Applet + N x SquareClassical extends Thread
  SquaresPool.java         # Applet + ScheduledThreadPoolExecutor(k) + N tasks
  SquaresWrapper.java      # JFrame harness, args: classical | pool
docs/
  team-roles.pdf           # 5-person split, who presents what
  profiling-guide.md       # VisualVM measurement protocol
```

## Build

```bash
cd src
javac SquareScreen.java SquareScreenLock.java SquareScreenUnsafe.java \
      SquaresClassical.java SquaresPool.java SquaresWrapper.java
```

## Run

```bash
# classical version (300 threads)
java SquaresWrapper classical

# pool version (4 pool threads, 300 tasks)
java SquaresWrapper pool
```

## Constants

- `N = 300` — number of squares
- `POOL_SIZE = 4` — pool threads
- `side = 10` px
- step period = `30 ms`
- canvas = `800 × 600`

## Profiling

Attach VisualVM to the running JVM. Record 60 s steady state for each version. Compare:

- thread count
- thread state distribution (RUNNABLE / TIMED_WAITING / BLOCKED)
- CPU usage
- heap usage

See `docs/profiling-guide.md`.
