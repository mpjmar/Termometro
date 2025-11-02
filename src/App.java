public class App {

	public static final String ROJO = "\u001B[31m";
	public static final String AZUL = "\u001B[34m";
	public static final String AMARILLO = "\u001B[33m";
	public static final String RESET = "\u001B[0m";
	public static final String CLEAN_SCREEN = "\033[H\033[2J";

	public static void imprimir(int grados, String color)
	{
		for (int i = 0; i < 50; i++)
			System.out.print(i < grados ? (color + "█" + RESET) : "░");
	}
    public static void main(String[] args) throws Exception {
        
		String titulo = "TERMÓMETRO DIGITAL";
		int longitud = titulo.length();
		int max = -10;
		while (true) {
			int grados = (int)(Math.random() * 51) - 10;
			max = grados > max ? grados : max;
			String colorTemp = grados < 10 ? AZUL : grados < 30 ? AMARILLO : ROJO;
			String colorMax = max < 10 ? AZUL : max < 30 ? AMARILLO : ROJO;

			System.out.printf("""
				╔══════════════════════════════════════════════════════╗
				║%s║
				╠══════════════════════════════════════════════════════╣
				║ Temperatura actual:%8s%3dºC%30s║
				║ Pico máximo:%15s%3dºC%30s║
				╠══════════════════════════════════════════════════════╣
					""",
					String.format("%" + Math.ceil(((double)54 - longitud) / 2) + "s%s%" + Math.floor(((double)54 - longitud)/ 2) + "s", "", titulo, ""),
					colorTemp, grados, RESET,
					colorMax, max, RESET
				);
			
			System.out.printf("║  ");
			imprimir(grados, colorTemp);
			System.out.println("  ║");

			System.out.println("""
				║                          |                           ║
				║ -10 ------------ 0 ------------ 25 ------------ 40ºC ║
				╚══════════════════════════════════════════════════════╝
					""");

			Thread.sleep(300);
			System.out.println(CLEAN_SCREEN);
		}
    }
}
// █░░