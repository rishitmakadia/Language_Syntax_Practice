from sympy import Matrix, symbols, simplify, pprint, eye, lcm

x = symbols('x')
A = Matrix([[5, 4], [1, 2]])

# 1. Characteristic Polynomial
char_poly = A.charpoly(x).as_expr()
print("\n1. Characteristic Polynomial:")
pprint(char_poly)

# 2. Eigenvalues and Eigenvectors
eigen_data = A.eigenvects()
print("\n2. Eigenvalues, Algebraic Multiplicity, and Eigenspaces:")
for val, mult, vecs in eigen_data:
    print(f"Eigenvalue: {val}, Algebraic Multiplicity: {mult}")
    print("Geometric Multiplicity:", len(vecs))
    for v in vecs:
        pprint(v)

# 3. Defective Matrix?
defective = any(mult > len(vecs) for _, mult, vecs in eigen_data)
print("\n3. Defective Matrix?:", "Yes" if defective else "No")

# 4. Cayley-Hamilton Verification
def verify_cayley_hamilton(matrix):
    poly = matrix.charpoly(x).as_expr()
    powers = [matrix**i for i in range(matrix.shape[0]+1)]
    coeffs = poly.as_poly().all_coeffs()
    result = Matrix.zeros(*matrix.shape)
    for coeff, power in zip(coeffs, reversed(powers)):
        result += coeff * power
    return simplify(result) == Matrix.zeros(*matrix.shape)

print("\n4. Cayley-Hamilton Verified?:", verify_cayley_hamilton(A))

# 5. Matrix Power (e.g., A^3)
print("\n5. A^3:")
pprint(A**3)

# 6. Minimal Polynomial (Brute Force Method)
def find_minimal_polynomial(matrix):
    n = matrix.shape[0]
    I = eye(n)
    poly = matrix.charpoly(x).as_poly()
    factors = poly.factor_list()[1]  # List of (factor, multiplicity)
    
    # Try combinations of powers of factors
    from itertools import product
    powers_list = list(product(*[range(1, m + 1) for _, m in factors]))
    
    for powers in powers_list:
        trial = 1
        for (factor, _), pow_ in zip(factors, powers):
            trial *= factor**pow_
        # Evaluate this polynomial at A
        coeffs = trial.as_poly().all_coeffs()
        result = Matrix.zeros(n)
        for i, coeff in enumerate(reversed(coeffs)):
            result += coeff * (matrix ** i)
        if result == Matrix.zeros(n):
            return trial

    return poly.as_expr()  # fallback

min_poly = find_minimal_polynomial(A)
print("\n6. Minimal Polynomial:")
pprint(min_poly)

# 7. Jordan Canonical Form
P, J = A.jordan_form()
print("\n7. Jordan Canonical Form (J):")
pprint(J)
print("\nSimilarity Matrix (P):")
pprint(P)
