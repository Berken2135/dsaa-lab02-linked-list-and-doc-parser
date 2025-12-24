package dsaa.lab02;

public class Link {
	public String ref;

	public Link(String ref) { // link classının constructırı
		this.ref = ref;
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;

		Link other = (Link) obj;
		return ref.equals(other.ref); // referans değerler aynıysa true farklıysa false döndürüyor
	}

	@Override
	public int hashCode() {
		return ref.hashCode();
	}

}
