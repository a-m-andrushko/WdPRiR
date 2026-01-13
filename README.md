⋅ _Mandelbrot_ folder contains a project that calculates the Mandelbrot set sequentially and parallelly for different grid sizes (measured in pixels), and analyses efficiency of both techniques.

_Mandelbrot.java_ is a Java source code that calculates the Mandelbrot set sequentially, _MandelbrotThreads.java_ implements as many threads as there are in the CPU for parallel computing, and _MandelbrotPoolsOne.java_ and _MandelbrotPoolsMany.java_ implement thread pools (again, with as many threads as there are in the CPU) for parallel computing. The difference between the last two files is the fact that the first one uses just one pool for all grid sizes, while the other one creates a separate pool for each grid size. The multithreading approach divides the given grid into as many parts as there are threads so that each thread calculates one part and the calculation is as parallel and efficient as possible. Pool approaches, additionally, test a method that divides the grid into smaller blocks of specific sizes that are submitted to them recursively until the whole set is calculated. All _.java_ files were written in IntelliJ IDEA Community Edition 2025.2.3 with its default compiler, but they can be executed in any other framework with a modern _.java_ compiler.

_Mandelbrot.ipynb_ is a Python script that visualises the comparison across all mentioned tests. For simplicity, it was written in Google Colab environment and can be launched in any modern browser.

'In progress: Identical project with the Mandelbrot set calculation and parallel computing efficiency testing rewritten in Python'.


⋅ _ParallelMergeSort_ contains a very simple project comparing sorting in sequential and parallel execution. _ParallelMergeSort.java_ is a Java source code that holds self-explanatory code with sorting and _ParallelMergeSort.ipynb_ is once again a Python script with results analysis and presentation.
