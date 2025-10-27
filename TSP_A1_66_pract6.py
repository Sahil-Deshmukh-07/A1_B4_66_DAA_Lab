class TourPlanner:
    def __init__(self, dist_matrix):
        self.dist = dist_matrix
        self.n = len(dist_matrix)
        self.memo = {}
        self.path_map = {}

    def find_cost(self, current, visited):
        key = (current, tuple(sorted(visited)))
        if key in self.memo:
            return self.memo[key]

        if len(visited) == self.n:
            return self.dist[current][0]  # return to start

        min_cost = float('inf')
        next_city = None

        for city in range(self.n):
            if city not in visited:
                new_visited = visited + [city]
                cost = self.dist[current][city] + self.find_cost(city, new_visited)
                if cost < min_cost:
                    min_cost = cost
                    next_city = city

        self.memo[key] = min_cost
        self.path_map[key] = next_city
        return min_cost

    def get_path(self, start):
        visited = [start]
        path = [start]
        while len(visited) < self.n:
            key = (path[-1], tuple(sorted(visited)))
            next_city = self.path_map.get(key)
            if next_city is None:
                break
            path.append(next_city)
            visited.append(next_city)
        path.append(start)
        return path

dist_matrix = [
    [0, 10, 15, 20],
    [5, 0, 9, 10],
    [6, 13, 0, 12],
    [8, 8, 9, 0]
]

planner = TourPlanner(dist_matrix)
tour_cost = planner.find_cost(0, [0])
tour_path = planner.get_path(0)

print("Minimum tour cost:", tour_cost)
print("Tour path:", tour_path)
print("Path taken:", " → ".join(str(city + 1) for city in tour_path))
