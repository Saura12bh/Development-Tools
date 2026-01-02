package praticePrg;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Data
@NoArgsConstructor
@AllArgsConstructor
class Emp {
	private int id;
	private String name;
}

public class DemoPrg {

	public static void main(String[] args) {
		Emp e = new Emp();
		e.setId(1);
		e.setName("Om");

		System.out.println(e.getId() + "\t" + e.getName());
		System.out.println(e);

		Emp e1 = new Emp(1, "sai");
		System.out.println(e1);

	}

}
