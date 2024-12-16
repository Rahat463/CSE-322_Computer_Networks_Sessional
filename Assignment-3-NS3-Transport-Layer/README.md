# Assignment 3 — TCP Congestion-Control Variants (NS-3)

An NS-3 study of **TCP congestion-control variants** and a custom tweak. See the
[specification](spec/ns3_assignment2.pdf) and the full
[report](report/2005048_report.pdf) for the generated plots and analysis.

## Variant Selection

The two variants are chosen from the student ID `x = 2005048`:

- `(x + 3) % 17 = 3` → **TcpHighSpeed**
- `(x² + 12) % 17 = 12` → **TcpLedbat**

## Tasks

**Task 1 — Comparison.** `tcp-variants-comparison.cc` is run with tracing
enabled. The simulation produces a set of `.data` files (congestion window,
throughput, RTT, etc.) which are plotted and then explained against the NS-3
source of each assigned variant.

**Task 2 — A tweak.** A small modification to one of the assigned variants:
**TcpHighSpeedPlus**, a tweaked version of TcpHighSpeed (deriving from
`TcpNewReno`) that adjusts the congestion-window growth to be smoother and more
adaptive under heavy congestion. The tweak lives in a copied file so the
original variant is untouched, and Task 1's evaluation is repeated for it.

## Code Layout

The `code/` folder contains only the files that were **added or modified**
relative to a stock `ns-3-dev` tree. The mapping to their real locations is in
[`code/relative_path.txt`](code/relative_path.txt).

| Path | Goes to | Purpose |
|------|---------|---------|
| [`code/tcp-variants-comparison.cc`](code/tcp-variants-comparison.cc) | `ns-3-dev/scratch/` | Task 1 simulation driver (tracing enabled). |
| [`code/tcp-highspeed-plus.cc`](code/tcp-highspeed-plus.cc) / [`.h`](code/tcp-highspeed-plus.h) | `ns-3-dev/src/internet/model/` | The custom **TcpHighSpeedPlus** congestion-control variant. |
| [`code/CMakeLists.txt`](code/CMakeLists.txt) | `ns-3-dev/src/internet/` | Registers the new variant in the `internet` module build. |
| [`code/wifi-tcp.cc`](code/wifi-tcp.cc) | `ns-3-dev/examples/wireless/` | Additional Wi-Fi + TCP example used for evaluation. |

## Build & Run

1. Copy the files into an `ns-3-dev` checkout per `relative_path.txt` (note the
   modified `src/internet/CMakeLists.txt`).
2. Configure and build:

   ```bash
   ./ns3 configure --enable-examples
   ./ns3 build
   ```

3. Run the comparison with tracing to generate the `.data` files:

   ```bash
   ./ns3 run "scratch/tcp-variants-comparison.cc -- --transport_prot=TcpHighSpeed --tracing=true"
   ```

   Substitute `TcpLedbat` or the custom `TcpHighSpeedPlus` for the other runs,
   then plot the resulting `.data` files.
