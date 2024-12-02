# #!/bin/bash

# # Output CSV file
# OUTPUT_FILE="network_metric.csv"

# # Header for the CSV file
#  echo "Number of Nodes, #Packets per Second, Speed of Nodes, avgThroughput,EndtoEnd Delay ,PDR ,Drop Ratio" > $OUTPUT_FILE

# #echo "Throughput,EndtoEnd Delay ,PDR ,Drop Ratio" > $OUTPUT_FILE

# # Arrays for parameter values

# PACKETS_PER_SECOND=(100 200 300 400)
# TOTAL_NODES=(20 40 70 100)
# NODE_SPEED=(5 10 15 20)

# # PACKETS_PER_SECOND=(100)
# # TOTAL_NODES=(20)
# # NODE_SPEED=(5)

# # Iterate over all combinations of parameters
# for pps in "${PACKETS_PER_SECOND[@]}"; do
# ./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=20 --packets_per_second=$pps --nodeSpeed=20
# done
# for nodes in "${TOTAL_NODES[@]}"; do
# ./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=$nodes --packets_per_second=100 --nodeSpeed=20
# done
# for speed in "${NODE_SPEED[@]}"; do
# ./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=20 --packets_per_second=100 --nodeSpeed=$speed
# done

# # num_nodes=(20 40 70 100)
# # packets_per_sec=(100 200 300 400)
# # speed_of_nodes=(5 10 15 20)

# # for nodes in "${num_nodes[@]}"; do
# #     for packets in "${packets_per_sec[@]}"; do
# #         for speed in "${speed_of_nodes[@]}"; do
# #            ./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=$nodes --packets_per_second=$packets --nodeSpeed=$speed

# #       # echo "Executing: $cmd"
# #         #     //eval $cmd
# #         #     if [ $? -ne 0 ]; then
# #         #         echo "Error: Command failed for nodes=$nodes, packets=$packets, speed=$speed"
# #         #         exit 1
# #         #     fi
# #         done
# #     done
# # done

# # echo "All simulations completed successfully."


#!/bin/bash

# Output CSV file
OUTPUT_FILE="network_metric.csv"

# Header for the CSV file
 echo "Number of Nodes, #Packets per Second, Speed of Nodes, Throughput,EndtoEnd Delay ,PDR ,Drop Ratio" > $OUTPUT_FILE

#echo "Throughput,EndtoEnd Delay ,PDR ,Drop Ratio" > $OUTPUT_FILE

# Arrays for parameter values

PACKETS_PER_SECOND=(100 200 300 400)
TOTAL_NODES=(20 40 70 100)
NODE_SPEED=(5 10 15 20)

# PACKETS_PER_SECOND=(100)

# TOTAL_NODES=(20)
# NODE_SPEED=(5)

# Iterate over all combinations of parameters
for pps in "${PACKETS_PER_SECOND[@]}"; do
./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=20 --packets_per_second=$pps --nodeSpeed=5
done
for nodes in "${TOTAL_NODES[@]}"; do
./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=$nodes --packets_per_second=100 --nodeSpeed=20
done
for speed in "${NODE_SPEED[@]}"; do
./ns3 run scratch/manet-routing-compare.cc -- --total_nodes=20 --packets_per_second=200 --nodeSpeed=$speed
done
