package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class th2 {
    public static int a(String str) {
        str.getClass();
        switch (str) {
            case "LEFT":
                return 2;
            case "REMOVING":
                return 4;
            case "REMOVED":
                return 3;
            case "ACTIVE":
                return 1;
            case "CLOSED":
                return 5;
            case "HIDDEN":
                return 6;
            default:
                throw new IllegalArgumentException(wn6.i("No such value ", str, " for ChatStatus"));
        }
    }

    public static /* synthetic */ String b(int i) {
        if (i == 1) {
            return "add";
        }
        if (i == 2) {
            return "remove";
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "UNKNOWN";
        }
        if (i == 2) {
            return "DIALOG";
        }
        if (i == 3) {
            return "CHAT";
        }
        if (i == 4) {
            return "CHANNEL";
        }
        if (i == 5) {
            return "GROUP_CHAT";
        }
        throw null;
    }

    public static /* synthetic */ String d(int i) {
        if (i == 1) {
            return "BLOCK";
        }
        if (i == 2) {
            return "UNBLOCK";
        }
        if (i == 3) {
            return "REMOVE";
        }
        if (i == 4) {
            return "ADD";
        }
        if (i == 5) {
            return "UPDATE";
        }
        throw null;
    }

    public static int e(int i, float f, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int f(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static String g(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.F());
        return sb.toString();
    }

    public static ArrayList h(int i, HashMap map, ArrayList arrayList, int i2, String str) {
        map.put(Integer.valueOf(i), arrayList);
        ArrayList arrayList2 = new ArrayList(i2);
        arrayList2.add(str);
        return arrayList2;
    }

    public static EnumMap i(float f, int i, EnumMap enumMap, yq4 yq4Var, nge ngeVar) {
        enumMap.put((EnumMap) yq4Var, (yq4) ah4.a(ah4.b(i, f)));
        return ngeVar.e();
    }

    public static void j(float f, int i, EnumMap enumMap, yq4 yq4Var) {
        enumMap.put((EnumMap) yq4Var, (yq4) ah4.a(ah4.b(i, f)));
    }

    public static void k(int i, HashMap map, String str, int i2, String str2) {
        map.put(str, Integer.valueOf(i));
        map.put(str2, Integer.valueOf(i2));
    }

    public static void l(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void m(HashMap map, String str, Integer num, int i, String str2) {
        map.put(str, num);
        map.put(str2, Integer.valueOf(i));
    }

    public static EnumMap n(float f, int i, EnumMap enumMap, yq4 yq4Var, nge ngeVar) {
        enumMap.put((EnumMap) yq4Var, (yq4) ah4.a(ah4.b(i, f)));
        return ngeVar.f();
    }

    public static /* synthetic */ String o(int i) {
        switch (i) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String p(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "GROUP_CHAT" : "CHANNEL" : "CHAT" : "DIALOG" : "UNKNOWN";
    }
}
