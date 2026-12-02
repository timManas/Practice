from ast import List




class Solution:
    def findMissingAndRepeatedValues(self, grid: List[List[int]]) -> List[int]:

        missing = 0
        repeated = 0

        numSet = set()

        for listArr in grid:
            for num in listArr:
                if num in numSet:
                    repeated = num
                numSet.add(num)

        print("numSet: ", numSet)

        listSet = list(numSet)
        sorted(listSet)

        current = 1
        max = len(grid[0])

        current = 1
        for num in listSet:
            print("num: ", num, "   current: ", current)

            if num != current:
                missing = current
                break

            current += 1

        if missing == 0:
            missing = max*max


        output = [repeated, missing]

        return output




def main():
    solution = Solution()
    grid = [[1, 3], [2, 2]]
    print("Missing Repeated: ", solution.findMissingAndRepeatedValues(grid) ,"\n")

    grid = [[9, 1, 7], [8, 9, 2], [3, 4, 6]]
    print("Missing Repeated: ", solution.findMissingAndRepeatedValues(grid),"\n")

    return

if __name__ == "__main__":
    main()