# Collision Detection vs. Avoidance: Where CSMA/CD, CSMA/CA, Ethernet, HDLC, and PPP Fit

Both CSMA/CD and CSMA/CA begin the same way, with a station listening to the medium before it sends. The difference is what happens once two stations transmit at the same moment (PowerCert Animated Videos, 2019).

CSMA/CD fits wired shared media, where a sender can hear a collision while still transmitting. On a wire, the remote signal might be only 1/100 as strong as the local one and is still detectable, so a classic Ethernet station notices the collision, sends a jam signal of up to 48 bits, and retries after a random backoff measured in 51.2 µs slot times (Dordal, 2023, Sections 2.1.5 and 2.1.6). CSMA/CA fits wireless, where the remote signal can be as weak as 1/1,000,000 of the transmitted one, so detecting a collision in progress is not feasible (Dordal, 2023, Section 4.1.2). Wi-Fi therefore treats a missing link-layer ACK as the sign of a collision and backs off randomly. For large packets it can also use RTS/CTS, because a large packet lost to a collision wastes a lot of throughput (Dordal, 2023, Sections 4.2.1.2 and 4.2.1.3). Detection wastes less airtime when it works. Avoidance adds waiting and ACK overhead, but it is the only workable choice when the sender cannot hear a collision.

Ethernet adapts to load mostly through hardware changes. On a shared segment with about 20 busy stations, Dordal (2023, Section 2.1.11) puts a realistic ceiling near 70% of capacity. Switches then split the network into small collision domains, and full-duplex links remove collisions altogether. At Gigabit speeds collisions simply don't occur, and 10 Gigabit Ethernet dropped them entirely (Dordal, 2023, Sections 2.2 and 2.3). Wi-Fi can't escape contention that way, so I'd expect it to slow down sooner as stations are added. Its backoff range doubles up to 1024, and a packet is discarded after seven failed attempts (Dordal, 2023, Section 4.2.1.2). When ACKs go missing, a sender may also drop to a lower bit rate to reduce noise-related errors (Dordal, 2023, Section 4.2.2).

HDLC and PPP run over point-to-point links with only two endpoints, so neither needs CSMA. HDLC frames start and end with the byte 0x7E, and bit stuffing (synchronous links) or byte stuffing (asynchronous links) keeps that flag out of the data. PPP builds on HDLC and is how many ISP subscribers connect, often as PPPoE over Ethernet (Dordal, 2023, Section 6.1.5.1; Neso Academy, 2020). With no contention, heavy traffic just fills the link. So a wired LAN suits Ethernet, wireless needs Wi-Fi's CSMA/CA, and a point-to-point link such as an ISP connection suits HDLC or PPP.

Question for the class: Wi-Fi brought collisions back while switched Ethernet nearly removed them. In a crowded dorm with many access points and hidden nodes, would you enable RTS/CTS for every packet despite its overhead, or only for large ones, and why?

## References

Dordal, P. L. (2023). *Introduction to computer networks* (2nd ed.). https://intronetworks.cs.luc.edu/current2/html/index.html

Neso Academy. (2020, March 21). *Point-to-Point Protocol (PPP)* [Video]. YouTube. https://www.youtube.com/watch?v=kKCwkRT_U8I

PowerCert Animated Videos. (2019, January 13). *CSMA/CD and CSMA/CA explained* [Video]. YouTube. https://www.youtube.com/watch?v=iKn0GzF5-IU
