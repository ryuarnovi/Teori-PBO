import os
import subprocess
from fpdf import FPDF

# Configuration
JAVA_FILE = "../teori-4/Laptop.java"
PDF_OUTPUT = "Laporan_PBO_Teori_4_Rizki.pdf"
IMAGE_FILE = "../image/teori4.png"
USER_NAME = "Rizki Ardiansyah Novianto"
USER_NIM = "A11.2024.15546"

class PBOReport(FPDF):
    def header(self):
        self.set_font('helvetica', 'B', 15)
        self.cell(0, 10, 'Laporan Tugas PBO - Teori 4', 0, 1, 'C')
        self.set_font('helvetica', 'B', 12)
        self.cell(0, 7, f'Nama: {USER_NAME}', 0, 1, 'C')
        self.cell(0, 7, f'NIM: {USER_NIM}', 0, 1, 'C')
        self.set_font('helvetica', '', 10)
        self.cell(0, 5, 'Tema: Elektronik (Class Laptop)', 0, 1, 'C')
        self.ln(10)

    def footer(self):
        self.set_y(-15)
        self.set_font('helvetica', 'I', 8)
        self.cell(0, 10, f'Halaman {self.page_no()}/{{nb}}', 0, 0, 'C')

def run_java():
    """Compiles and runs the Java file, returns the output."""
    try:
        # Compile dari parent directory karena path Laptop.java relatif
        # Tapi karena script ini dijalankan di teori-3, kita harus hati-hati dengan classpath
        class_name = "Laptop"
        java_dir = "../teori-4"
        subprocess.run(["javac", JAVA_FILE], check=True)
        result = subprocess.run(["java", "-cp", java_dir, class_name], capture_output=True, text=True, check=True)
        return result.stdout
    except Exception as e:
        return f"Error running Java: {str(e)}"

def main():
    print("Memeriksa file...")
    
    if not os.path.exists(IMAGE_FILE):
        print(f"Error: File diagram '{IMAGE_FILE}' tidak ditemukan.")
        print("Pastikan Anda sudah meng-generate gambar untuk Teori 4 terlebih dahulu.")
        return

    if not os.path.exists(JAVA_FILE):
        print(f"Error: File Java '{JAVA_FILE}' tidak ditemukan.")
        return

    with open(JAVA_FILE, 'r') as f:
        source_code = f.read()
        
    print("Menjalankan program Java...")
    execution_result = run_java()
    
    print("Menyusun PDF...")
    pdf = PBOReport()
    pdf.alias_nb_pages()
    pdf.add_page()
    
    # Section 1: Class Diagram
    pdf.set_font('helvetica', 'B', 12)
    pdf.cell(0, 10, '1. Class Diagram', 0, 1)
    # Menyesuaikan lebar agar pas di halaman
    pdf.image(IMAGE_FILE, x=10, w=190)
    pdf.ln(10)
    
    # Section 2: Source Code
    pdf.add_page()
    pdf.set_font('helvetica', 'B', 12)
    pdf.cell(0, 10, '2. Source Code (Java)', 0, 1)
    pdf.set_font('courier', '', 9)
    pdf.multi_cell(0, 5, source_code, border=1)
    pdf.ln(10)
    
    # Section 3: Hasil Run
    pdf.set_font('helvetica', 'B', 12)
    pdf.cell(0, 10, '3. Hasil Run (Output)', 0, 1)
    pdf.set_font('courier', '', 10)
    pdf.multi_cell(0, 5, execution_result, border=1)
    
    pdf.output(PDF_OUTPUT)
    
    print(f"\nSukses!")
    print(f"- File PDF: {PDF_OUTPUT}")

if __name__ == "__main__":
    main()
