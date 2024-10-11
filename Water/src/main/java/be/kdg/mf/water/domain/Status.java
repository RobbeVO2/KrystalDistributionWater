package be.kdg.mf.water.domain;

public enum Status {
    IO, // bunker operation
    BO, // inspection operation
    LOADING, // the ship is being loaded with material
    FINISHED // the ship is ready to depart
}
