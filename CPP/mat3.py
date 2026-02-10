import numpy as np
from sympy import symbols, Matrix, simplify, solve, lambdify
import matplotlib.pyplot as plt

# Define vectors
u = np.array([3, 4])
v = np.array([2, -1])
w = np.array([1, 2])

# --- 1. Inner Products ---
def standard_inner_product(a, b):
    return np.dot(a, b)

def custom_inner_product(a, b):
    # Custom inner product example: u^T * A * v
    A = np.array([[2, 1], [1, 3]])
    return a @ A @ b

print("1. Standard Inner Product:", standard_inner_product(u, v))
print("1. Custom Inner Product:", custom_inner_product(u, v))

# --- 2. Vector Length / Norm ---
def vector_length(a):
    return np.linalg.norm(a)

print("2. Length of u:", vector_length(u))
print("2. Length of v:", vector_length(v))

# --- 3. Unit Vectors ---
def unit_vector(a):
    return a / np.linalg.norm(a)

print("3. Unit vector of u:", unit_vector(u))

# --- 4. Angle Between Vectors ---
def angle_between_vectors(a, b):
    cos_theta = np.dot(a, b) / (np.linalg.norm(a) * np.linalg.norm(b))
    angle_rad = np.arccos(np.clip(cos_theta, -1.0, 1.0))
    return np.degrees(angle_rad)

print("4. Angle between u and v:", angle_between_vectors(u, v), "degrees")

# --- 5. Vector Inequalities ---
def verify_inequalities(a, b):
    dot = np.dot(a, b)
    norm_a = np.linalg.norm(a)
    norm_b = np.linalg.norm(b)
    print("5. Parallelogram Law:", np.allclose(norm_a**2 + norm_b**2, 0.5 * (np.linalg.norm(a+b)**2 + np.linalg.norm(a-b)**2)))
    print("5. Triangle Inequality:", norm_a + norm_b >= np.linalg.norm(a + b))
    print("5. Cauchy-Schwarz:", abs(dot) <= norm_a * norm_b)

verify_inequalities(u, v)

# --- 6. Projection of u onto w (Fourier Coefficient) ---
def projection(u, w):
    return (np.dot(u, w) / np.dot(w, w)) * w

proj = projection(u, w)
print("6. Projection of u on w:", proj)

# --- 7. Gram-Schmidt ---
def gram_schmidt(vectors):
    ortho = []
    for v in vectors:
        for u in ortho:
            v = v - np.dot(v, u) / np.dot(u, u) * u
        ortho.append(v)
    return [vec / np.linalg.norm(vec) for vec in ortho]

vectors = [np.array([1, 1]), np.array([1, -1])]
gs = gram_schmidt(vectors)
print("7. Gram-Schmidt Orthonormal Set:")
for vec in gs:
    print(vec)

# --- 8. Orthogonal Complement of w ---
def orthogonal_complement(w):
    w_sym = Matrix(w)
    x, y = symbols('x y')
    v = Matrix([x, y])
    eq = w_sym.dot(v)
    sol = solve(eq, (x, y))
    print("8. Orthogonal Complement Equation:", eq)
    print("8. Orthogonal Complement Solution:", sol)

orthogonal_complement(w)

# --- 9. QR Factorization ---
def qr_factorization(A):
    Q, R = np.linalg.qr(A)
    return Q, R

A = np.array([[1, 1], [1, -1]])
Q, R = qr_factorization(A)
print("9. QR Factorization:")
print("Q =", Q)
print("R =", R)

# --- 10. Least Squares Method ---
def least_squares(A, b):
    x, residuals, rank, s = np.linalg.lstsq(A, b, rcond=None)
    return x

A = np.array([[1, 1], [1, 2], [1, 3]])
b = np.array([6, 5, 7])
x_ls = least_squares(A, b)
print("10. Least Squares Solution:", x_ls)
