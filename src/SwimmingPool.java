public class SwimmingPool {
    public void swimmingPool() {
        int volume = 1200;
        int fillingSpeed = 30;
        int devastationSpeed = 10;

        int currentPoolVolume = 0;
        int resultTime = 0;

        while (currentPoolVolume != volume) {
            currentPoolVolume = currentPoolVolume + fillingSpeed - devastationSpeed;
            resultTime++;

        }

        System.out.println("Литров в бассейне: " + currentPoolVolume);
        System.out.println("Бассейн набрался за: " + resultTime);
    }
}
