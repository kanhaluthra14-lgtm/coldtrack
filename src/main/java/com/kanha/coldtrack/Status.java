package com.kanha.coldtrack;

public enum Status {
    OK, // Latest reading at or below the zone's limit
    WARNING, // warm right now, but for less than 30 minutes
    PROBLEM, // warm for 30 minutes or more
    GAP  // no reading for 5+ minutes: we're blind

}