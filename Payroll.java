public class Payroll{
static double hra(double b){return b*0.2;}
static double da(double b){return b*0.1;}
static double gross(double b){return b+hra(b)+da(b);}
static double tax(double g){return g>50000?g*0.10:g*0.05;}
}