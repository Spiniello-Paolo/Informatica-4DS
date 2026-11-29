public static int[][] triangleTartaglia(int exponent) {
    int[][] triangle = new int[exponent * 2 + 1][exponent * 2 + 1];

    triangle[0][exponent] = 1;

    for (int i = 1; i < exponent + 1; i++) {
        for (int j = 0; j < triangle[0].length; j++) {
            if (j > 0 && j < triangle[0].length - 1) {
                triangle[i][j] = triangle[i - 1][j - 1] + triangle[i - 1][j + 1];
            } else if (j == 0) triangle[i][j] = triangle[i - 1][j + 1];
            else if (j == exponent * 2) triangle[i][j] = triangle[i - 1][j - 1];
        }
    }
    return triangle;
}

public static void main() {
    int exponent = 10;
    int[][] triangle = new int[exponent * 2 + 1][exponent * 2 + 1];

    for (int i = 0; i < triangle.length; i++) {
        for (int j = 0; j < triangle[0].length; j++) {
            triangle[i][j] = 0;
        }
    }

    triangle = triangleTartaglia(exponent);

    for (int i = 0; i < exponent + 1; i++) {
        for (int j = 0; j < triangle[0].length; j++) {
            if (triangle[i][j] == 0) IO.print("   ");
            else if (triangle[i][j] < 10) IO.print(" " + triangle[i][j] + " ");
            else if (triangle[i][j] < 100) IO.print(" " + triangle[i][j]);
            else IO.print(triangle[i][j]);
        }
        IO.println();
    }
}
