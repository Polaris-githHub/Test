import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numIndex) {
        List<List<Integer>> ret = new ArrayList<>();
        //第一行唯一的1
        List<Integer> list = new ArrayList<>();
        list.add(1);
        ret.add(list);
        //剩下的行
        for(int i = 1;i < numIndex;i++){
            List<Integer> nowRows = new ArrayList<>();
            //每一行的第一个数1
            nowRows.add(1);
            //中间的数，满足[i][j]=[i-1][j]+[i-1][j-1]
            List<Integer> preRow = ret.get(i-1);
            for(int j = 1;j < i;j++){
                int ans = preRow.get(j) + preRow.get(j-1);
                nowRows.add(ans);
            }
            //最后一个数1
            nowRows.add(1);
            ret.add(nowRows);
        }
        return ret;
    }
}

public List<Integer> getRow(int rowIndex) {
    List<Integer> row = new ArrayList<>();
    for (int i = 0; i <= rowIndex; i++) {
        row.add(1); // 每次添加新元素
        // 从后往前更新，防止覆盖前面需要的值
        for (int j = i - 1; j > 0; j--) {
            row.set(j, row.get(j) + row.get(j - 1));
        }
    }
    return row;
}

void main() {
}