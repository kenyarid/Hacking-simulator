package programa;

public class Mision {

	private String NombreMision;
	private String dificultad;
	private int intentos;
	private int numMision;// saber el numero de mision
	private boolean misionCompletada;
	// -- PARA LAS MISIONES--
	private String[] preguntas;
	private String[] respuestas;
	
	
	// GETTERS & SETTERS ---------------------
	public String getNombreMision() {
		 return NombreMision;
	 }


	 public void setNombreMision(String nombreMision) {
		 NombreMision = nombreMision;
	 }


	 public String getDificultad() {
		 return dificultad;
	 }


	 public void setDificultad(String dificultad) {
		 this.dificultad = dificultad;
	 }


	 public int getIntentos() {
		 return intentos;
	 }


	 public void setIntentos(int intentos) {
		 this.intentos = intentos;
	 }


	 public int getNum() {
		 return numMision;
	 }


	 public void setNum(int numMision) {
		 this.numMision = numMision;
	 }


	 public boolean isMisionCompletada() {
		 return misionCompletada;
	 }


	 public void setMisionCompletada(boolean misionCompletada) {
		 this.misionCompletada = misionCompletada;
	 }


	 public String[] getPreguntas() {
		 return preguntas;
	 }


	 public void setPreguntas(String[] preguntas) {
		 this.preguntas = preguntas;
	 }


	 public String[] getRespuestas() {
		 return respuestas;
	 }


	 public void setRespuestas(String[] respuestas) {
		 this.respuestas = respuestas;
	 }
	
	
	// constructoress----
	 public Mision(int numMision, String NombreMision, String dificultad,int intentos, String[] preguntas,String[] respuestas) {

		   this.numMision = numMision;
		   this.NombreMision = NombreMision;
		   this.dificultad = dificultad;
		   this.intentos = intentos;
		   this.preguntas = preguntas;
		   this.respuestas = respuestas;
	 }


	 
	//------------------- MISIONES PREDETERMINADAS----------------------------------
	
		// 3 preguntas - tres inentos por pregunta
		// serán 30 por pregunta y si se equivoca será menos 10 pts
	 
	// MISION 1
	 
	public static Mision[] crearMisiones()
	{
		// ------------- MISION 1-------------
		  Mision mision1 = new Mision(1, "ENCONTRAR A LOS DRONES DE DESAMBLAJE", "Fácil", 3, 
				  new String[] {"¿Cuanto es 2+2 ?", "¿Cuanto es 5+5?", "¿cuanto es 10+3?" } ,
				  new String[] {"4", "10","13" }) ;            
		  
		 
		  
		  
		  Mision mision2 = new Mision(2, "INFILTRARSE EN SU SISTEMA", "Medio", 2, 
				  new String[] {"¿Cuanto es 15+15 ?", "contesta 15" },
				  new String[] {"30","contesta 15" }) ;            
		  
		  Mision mision3 = new Mision(3, "LOBOTOMÍA DIGITAL", "Medio", 1, 
				  new String[] {"¿Cuanto es 5*5 ?"},
				  new String[] {"25" }) ;     
		  return new Mision [] {mision1,mision2, mision3};
	}
		
			
			
	
}
