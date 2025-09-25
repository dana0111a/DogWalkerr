public static void main(String[] args) {
    DogWalkCompany company = new DogWalkCompany();

    company.addDogs(12, 10);
    company.addDogs(13, 3);
    company.addDogs(14, 7);

    System.out.println("Company schedule:");
    System.out.println(company);

    DogWalker walker = new DogWalker(company, 4);

    int walkedAtNoon = walker.walkDogs(12);
    System.out.println("Walker walked " + walkedAtNoon + " dogs at noon.");

    System.out.println("Updated schedule:");
    System.out.println(company);

    int pay = walker.dogWalkShift(13, 15);
    System.out.println("Total pay for shift: $" + pay);

    System.out.println("Final schedule:");
    System.out.println(company);
}