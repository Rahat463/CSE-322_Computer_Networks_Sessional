# Assignment 2 — AODV & R-AODV Routing in MANETs (NS-3)

An NS-3 study of the **AODV** (Ad hoc On-demand Distance Vector) routing protocol
for mobile ad hoc networks, plus a modified **R-AODV** variant. See the
[specification](spec/ns3_assignment1.pdf) and the full
[report](report/2005048_report.pdf) for plots and analysis.

## Tasks

**Task 1 — Baseline AODV over 802.11.** Simulate a high-rate mobile wireless
network with AODV as the routing protocol, sweeping:

- Number of nodes: 20, 40, 70, 100
- Packets per second: 100, 200, 300, 400
- Node speed: 5, 10, 15, 20 m/s

For each configuration the following metrics are measured (via **FlowMonitor**)
and plotted:

- Network throughput
- End-to-end delay
- Packet delivery ratio (PDR)
- Packet drop ratio

**Task 2 — R-AODV.** A copy of the NS-3 `aodv` module is created as a new
`raodv` module (all references renamed), then modified to implement **R-AODV
(Reverse-AODV)**. The bulk of the changes are in
[`raodv-routing-protocol.cc`](code/raodv/model/raodv-routing-protocol.cc) and the
R-AODV packet format in
[`raodv-packet.cc`](code/raodv/model/raodv-packet.cc) /
[`raodv-packet.h`](code/raodv/model/raodv-packet.h).

**Task 3 — R-AODV evaluation.** Task 1 repeated with the R-AODV module and the
results compared against the baseline.

## Code Layout

The `code/` folder contains only the files that were **added or modified**
relative to a stock `ns-3-dev` tree. The mapping to their real locations is in
[`code/relative_path.txt`](code/relative_path.txt).

| Path | Goes to | Purpose |
|------|---------|---------|
| [`code/manet-routing-compare.cc`](code/manet-routing-compare.cc) | `ns-3-dev/scratch/` | Task 1/3 simulation driver (CLI-parameterized). |
| [`code/raodv/`](code/raodv/) | `ns-3-dev/src/raodv/` | The full R-AODV module (model, helper, examples, tests). |
| [`code/run.sh`](code/run.sh) | — | Bash script sweeping all parameter combinations. |

## Build & Run

1. Copy the files into an `ns-3-dev` checkout per `relative_path.txt`
   (`scratch/manet-routing-compare.cc` and `src/raodv/`).
2. Configure and build NS-3:

   ```bash
   ./ns3 configure --enable-examples
   ./ns3 build
   ```

3. Run a single configuration (all parameters are CLI-settable):

   ```bash
   ./ns3 run "scratch/manet-routing-compare.cc -- --total_nodes=20 --packets_per_second=100 --nodeSpeed=20"
   ```

4. Or sweep every combination with the provided script (see `run.sh`). Metrics
   are written to CSV for plotting.
