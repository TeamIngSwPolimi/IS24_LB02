package card;

class ResourceCard extends GameCard {
}

class GoldCard extends GameCard {
    private Mission mission;

    public Mission getMission() {
        return mission;
    }
}
