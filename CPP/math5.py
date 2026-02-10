import numpy as np
from sympy import Matrix, symbols, simplify, diag, pprint, Poly
from sympy.matrices import matrix_multiply_elementwise
from numpy.linalg import svd
from sklearn.decomposition import PCA

# 1. Orthogonal Diagonalization of Real Symmetric Matrix
def orthogonal_diagonalization(A):
    # Check symmetric
    if not A == A.T:
        raise ValueError("Matrix is not symmetric")

    # Eigen decomposition
    P, D = A.diagonalize()
    # Check orthogonality of P
    orthogonal = simplify(P.T * P) == Matrix.eye(P.shape[0])

    print("Orthogonal matrix P:")
    pprint(P)
    print("Diagonal matrix D:")
    pprint(D)
    print("Is P orthogonal?:", orthogonal)
    return P, D

# 2. Compute A^n using diagonalization
def power_using_diagonalization(A, n):
    P, D = A.diagonalize()
    Dn = D**n
    An = simplify(P * Dn * P.inv())
    return An

# 3. Quadratic Form analysis
def quadratic_form_analysis(coeff_dict, variables):
    """
    coeff_dict: dict with keys as tuple (i,j) indices and values as coefficient
    variables: list of sympy symbols
    """

    n = len(variables)
    Q = Matrix.zeros(n)
    for (i,j), c in coeff_dict.items():
        Q[i,j] = c
        Q[j,i] = c  # symmetric

    print("Quadratic Form matrix Q:")
    pprint(Q)

    # Canonical form via orthogonal diagonalization
    P, D = orthogonal_diagonalization(Q)
    
    # Rank
    rank = D.rank()
    # Signature = (# positive eigenvalues - # negative eigenvalues)
    eigvals = D.diagonal()
    pos = sum([1 for val in eigvals if val > 0])
    neg = sum([1 for val in eigvals if val < 0])
    sig = pos - neg

    print("Rank of Q:", rank)
    print("Signature of Q:", sig)

    print("Canonical form (diagonal matrix):")
    pprint(D)

    return Q, P, D, rank, sig

# 4. Singular Value Decomposition (SVD)
def singular_value_decomposition(M):
    U, s, VT = svd(M)
    S = np.zeros(M.shape)
    S[:len(s), :len(s)] = np.diag(s)
    print("U matrix:")
    print(U)
    print("Singular values (diagonal matrix S):")
    print(S)
    print("V^T matrix:")
    print(VT)
    return U, S, VT

# 5. PCA for dimensionality reduction
def pca_compression(data, n_components):
    pca = PCA(n_components=n_components)
    compressed_data = pca.fit_transform(data)
    print(f"Explained variance ratio by first {n_components} components:")
    print(pca.explained_variance_ratio_)
    print("Compressed data:")
    print(compressed_data)
    return compressed_data

print("\n=== 1. Orthogonal Diagonalization ===")
A = Matrix([[4, 1], [1, 3]])
P, D = orthogonal_diagonalization(A)
print("\n=== 2. A^n using Diagonalization ===")
n = 3
An = power_using_diagonalization(A, n)
pprint(An)
print("\n=== 3. Quadratic Form Analysis ===")
x, y = symbols('x y')
coeffs = {(0,0): 4, (0,1): 1, (1,1): 3}  # represents 4x^2 + 2xy + 3y^2
Q, P, D, rank, sig = quadratic_form_analysis(coeffs, [x,y])
print("\n=== 4. Singular Value Decomposition ===")
M = np.array([[3, 1], [1, 3]])
U, S, VT = singular_value_decomposition(M)
print("\n=== 5. PCA Dimensionality Reduction ===")
data = np.array([[2.5, 2.4],[0.5, 0.7],[2.2, 2.9],[1.9, 2.2],[3.1, 3.0],
                 [2.3, 2.7],[2, 1.6],[1, 1.1],[1.5, 1.6],[1.1, 0.9]])
compressed_data = pca_compression(data, n_components=1)
