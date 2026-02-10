import numpy as np
from numpy.linalg import norm, eig, matrix_power, lstsq
from scipy.linalg import qr
from sympy import Matrix, symbols, simplify, eye, zeros, cos, acos

# pip install numpy scipy sympy
# python -m pip install --user numpy scipy sympy

# Use Virtual Environment
# python -m venv myenv
# myenv\Scripts\activate
# pip install numpy scipy sympy



# 1. Verify orthogonality of basis
def is_orthogonal(basis):
    for i in range(len(basis)):
        for j in range(i+1, len(basis)):
            if not np.isclose(np.dot(basis[i], basis[j]), 0):
                return False
    return True

# 2. Find length (norm) of a vector
def vector_length(v):
    return norm(v)

# 3. Angle between two vectors
def angle_between(v1, v2):
    cos_theta = np.dot(v1, v2) / (norm(v1) * norm(v2))
    return np.degrees(np.arccos(cos_theta))

# 4. QR factorization
def qr_factorization(mat):
    Q, R = qr(mat)
    return Q, R

# 5. Least square solution
def least_squares_solution(A, b):
    x, _, _, _ = lstsq(A, b, rcond=None)
    return x

# 6. Eigenvalues and Eigenvectors
def eigen_info(mat):
    vals, vecs = eig(mat)
    return vals, vecs

# 7. Characteristic polynomial only (minimal polynomial requires custom method)
def characteristic_polynomial(mat):
    M = Matrix(mat)
    x = symbols('x')
    return simplify(M.charpoly(x).as_expr())

# 8. Eigen space for each eigenvalue
def eigen_spaces(mat):
    M = Matrix(mat)
    return M.eigenvects()

# 9. Cayley-Hamilton Theorem verification and matrix powers
def verify_cht(mat):
    M = Matrix(mat)
    x = symbols('x')
    char_poly = M.charpoly(x)
    coeffs = char_poly.all_coeffs()  # Coefficients from highest degree to constant

    result = Matrix.eye(M.shape[0]) * 0  # Zero matrix
    for i, coeff in enumerate(coeffs):
        power = M**(len(coeffs) - i - 1)
        result += coeff * power

    return result == Matrix.zeros(*M.shape)


def matrix_power_result(mat, p):
    return matrix_power(mat, p)


# Example Inputs
basis = [np.array([1, 0]), np.array([0, 1])]
v = np.array([3, 4])
v1 = np.array([1, 2])
v2 = np.array([2, 3])
A = np.array([[1, 1], [1, -1], [1, 2]])
b = np.array([2, 0, 3])
mat = np.array([[2, 1], [1, 2]])

# Running
print("1. Orthogonality of basis:", is_orthogonal(basis))
print("2. Vector length:", vector_length(v))
print("3. Angle between vectors:", angle_between(v1, v2))
Q, R = qr_factorization(mat)
print("4. QR Factorization:\nQ =", Q, "\nR =", R)
print("5. Least Squares Solution:", least_squares_solution(A, b))
vals, vecs = eigen_info(mat)
print("6. Eigenvalues:", vals, "\nEigenvectors:\n", vecs)
print("7. Characteristic Polynomial:", characteristic_polynomial(mat))
print("8. Eigenspaces:", eigen_spaces(mat))
print("9. Cayley-Hamilton Verified:", verify_cht(mat))
print("9. Matrix raised to power 3:\n", matrix_power_result(mat, 3))
