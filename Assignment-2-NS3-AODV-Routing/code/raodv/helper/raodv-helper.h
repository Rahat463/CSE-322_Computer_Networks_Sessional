/* -*- Mode:C++; c-file-style:"gnu"; indent-tabs-mode:nil; -*- */
/*
 * Copyright (c) 2009 IITP RAS
 * Copyright (c) 2024 Sheikh Azizul Hakim
 *
 * This program is free software; you can redistribute it and/or modify
 * it under the terms of the GNU General Public License version 2 as
 * published by the Free Software Foundation;
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program; if not, write to the Free Software
 * Foundation, Inc., 59 Temple Place, Suite 330, Boston, MA  02111-1307  USA
 *
 * Based on
 *      NS-2 AODV model developed by the CMU/MONARCH group and optimized and
 *      tuned by Samir Das and Mahesh Marina, University of Cincinnati;
 *
 *      AODV-UU implementation by Erik Nordström of Uppsala University
 *      http://core.it.uu.se/core/index.php/AODV-UU
 *
 *      A Reverse AODV Routing Protocol in Ad Hoc Mobile Networks
 *      https://dl.ifip.org/db/conf/euc/eucw2006/KimTA06.pdf 
 *
 * Authors (AODV):      Elena Buchatskaia <borovkovaes@iitp.ru>
 *                      Pavel Boyko <boyko@iitp.ru>
 * Authors (R-AODV):    Sheikh Azizul Hakim <hakim@cse.buet.ac.bd>
 */
 

#ifndef RAODV_HELPER_H
#define RAODV_HELPER_H

#include "ns3/object-factory.h"
#include "ns3/node.h"
#include "ns3/node-container.h"
#include "ns3/ipv4-routing-helper.h"

namespace ns3 {
/**
 * \ingroup aodv
 * \brief Helper class that adds RAODV routing to nodes.
 */
class RaodvHelper : public Ipv4RoutingHelper
{
public:
  RaodvHelper ();

  /**
   * \returns pointer to clone of this RaodvHelper
   *
   * \internal
   * This method is mainly for internal use by the other helpers;
   * clients are expected to free the dynamic memory allocated by this method
   */
  RaodvHelper* Copy (void) const;

  /**40,100, 5,5.13987,0.0779658,0.268977,0.703309
40,200, 5,14.6385,0.106294,0.199931,0.789896
40,300, 5,8.02057,0.111015,0.15076,0.824789
40,400, 5,8.89483,0.13937,0.153859,0.833171
   * \param node the node on which the routing protocol will run
   * \returns a newly-created routing protocol
   *
   * This method will be called by ns3::InternetStackHelper::Install
   *
   * \todo support installing RAODV on the subset of all available IP interfaces
   */
  virtual Ptr<Ipv4RoutingProtocol> Create (Ptr<Node> node) const;
  /**
   * \param name the name of the attribute to set
   * \param value the value of the attribute to set.
   *
   * This method controls the attributes of ns3::aodv::RoutingProtocol
   */
  void Set (std::string name, const AttributeValue &value);
  /**
   * Assign a fixed random variable stream number to the random variables
   * used by this model.  Return the number of streams (possibly zero) that
   * have been assigned.  The Install() method of the InternetStackHelper
   * should have previously been called by the user.
   *
   * \param stream first stream index to use
   * \param c NodeContainer of the set of nodes for which RAODV
   *          should be modified to use a fixed stream
   * \return the number of stream indices assigned by this helper
   */
  int64_t AssignStreams (NodeContainer c, int64_t stream);

private:
  /** the factory to create RAODV routing object */
  ObjectFactory m_agentFactory;

    uint32_t getSizeOfControlPackets();

    uint32_t getSizeOfControlPackets(NodeContainer nodes);
};

}

#endif /* RAODV_HELPER_H */
