#include <iostream>
#include <vector>
#include <iomanip>
#include <limits>

using namespace std;

double OBST(const vector<int>& keys, const vector<double>& p, const vector<double>& q, int n) {
    vector<vector<double> > e(n + 1, vector<double>(n + 1, 0));
    vector<vector<double> > w(n + 1, vector<double>(n + 1, 0));
    vector<vector<int> > root(n, vector<int>(n, 0));

    for (int i = 0; i <= n; ++i) {
        e[i][i] = q[i];
        w[i][i] = q[i];
    }

    for (int l = 1; l <= n; ++l) {
        for (int i = 0; i <= n - l; ++i) {
            int j = i + l;
            e[i][j] = numeric_limits<double>::max();
            w[i][j] = w[i][j - 1] + p[j - 1] + q[j];

            for (int r = i; r < j; ++r) {
                double cost = e[i][r] + e[r + 1][j] + w[i][j];
                if (cost < e[i][j]) {
                    e[i][j] = cost;
                    root[i][j - 1] = r;
                }
            }
        }
    }

    return e[0][n];
}

int main() {
    int n;
    cout << "Enter number of keys: ";
    cin >> n;

    vector<int> keys(n);
    cout << "Enter keys: ";
    for (int i = 0; i < n; ++i) {
        cin >> keys[i];
    }

    vector<double> p(n);
    cout << "Enter p[i]: ";
    for (int i = 0; i < n; ++i) {
        cin >> p[i];
    }

    vector<double> q(n + 1);
    cout << "Enter q[i]: ";
    for (int i = 0; i <= n; ++i) {
        cin >> q[i];
    }

    double minCost = OBST(keys, p, q, n);
    cout << fixed << setprecision(4);
    cout << "OBST Cost: " << minCost << endl;

    return 0;
}