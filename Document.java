package dsaa.lab02;

import java.util.Scanner;

public class Document {
	public String name; // doküman adı
	public OneWayLinkedList<Link> links; // linklerin linked list halinde tutan obje

	public Document(String name, Scanner scan) {
		// TODO
		this.name = name;
		this.links = new OneWayLinkedList<>(); // yeni linkleri depolamak için boş linked list oluşturuyor
		load(scan);
	}

	public void load(Scanner scan) {
		// TODO
		while (scan.hasNextLine()) {
			String line = scan.nextLine().trim(); // tüm satırı okuyup boşlukları siliyor

			if (line.equalsIgnoreCase("eod"))
				break;

			String[] tokens = line.split(" ");

			for (String token : tokens) {
				if (token.startsWith("link=")) {
					String extractedLink = token.substring(5);

					if (correctLink(extractedLink)) {
						links.add(new Link(extractedLink));

					}
				}
			}
		}
	}

	// accepted only small letters, capitalic letter, digits nad '_' (but not on the
	// begin)
	private static boolean correctLink(String link) { //link içerisinde olup olmaması gereken harflari kontrol eder
		return link.matches("[a-zA-Z][a-zA-Z0-9_]*");
	}

	@Override
	public String toString() {
		StringBuilder output = new StringBuilder("Document: " + name + "\n"); //string oluşturuyor

		for (Link link : links) {  // her linki ekleyerek aşağı atlar
			output.append(link.ref).append("\n");
		}
		return output.toString().trim();
	}

}
