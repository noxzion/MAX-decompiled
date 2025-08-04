package defpackage;

import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

/* loaded from: classes2.dex */
public abstract /* synthetic */ class c3d {
    public static final void a(int i, View view, ViewGroup viewGroup) {
        int iT = hr1.t(i);
        if (iT == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    view.toString();
                    viewGroup2.toString();
                }
                viewGroup2.removeView(view);
                return;
            }
            return;
        }
        if (iT == 1) {
            if (Log.isLoggable("FragmentManager", 2)) {
                view.toString();
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null) == null) {
                if (Log.isLoggable("FragmentManager", 2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.addView(view);
            }
            view.setVisibility(0);
            return;
        }
        if (iT == 2) {
            if (Log.isLoggable("FragmentManager", 2)) {
                view.toString();
            }
            view.setVisibility(8);
        } else {
            if (iT != 3) {
                return;
            }
            if (Log.isLoggable("FragmentManager", 2)) {
                view.toString();
            }
            view.setVisibility(4);
        }
    }

    public static /* synthetic */ int b(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 10;
        }
        if (i == 3) {
            return 20;
        }
        throw null;
    }

    public static /* synthetic */ String c(int i) {
        if (i == 1) {
            return "UNKNOWN";
        }
        if (i == 2) {
            return "SYSTEM";
        }
        if (i == 3) {
            return "USER";
        }
        throw null;
    }

    public static int d(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int e(int i, int i2, mge mgeVar) {
        return (mgeVar.hashCode() + i) * i2;
    }

    public static int f(List list, int i, int i2) {
        return (list.hashCode() + i) * i2;
    }

    public static hc9 g(n7c n7cVar, Class cls, String str, String str2) {
        n7cVar.getClass();
        return new hc9(cls, str, str2);
    }

    public static i4e h(ArrayList arrayList, i4e i4eVar) {
        arrayList.add(i4eVar);
        return new i4e();
    }

    public static String i(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static StringBuilder j(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static EnumMap k(long j, EnumMap enumMap, yq4 yq4Var, Class cls) {
        enumMap.put((EnumMap) yq4Var, (yq4) new ah4(j));
        return new EnumMap(cls);
    }

    public static void l(int i, j4e j4eVar, long j, i4e i4eVar) {
        i4eVar.a(new xa0(i, j4eVar, j));
    }

    public static void m(long j, EnumMap enumMap, yq4 yq4Var) {
        enumMap.put((EnumMap) yq4Var, (yq4) new ah4(j));
    }

    public static /* synthetic */ void n(pg7 pg7Var) {
        throw new ClassCastException();
    }

    public static void o(String str, String str2) {
        ez3.j0(str + str2);
    }

    public static /* synthetic */ String p(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "NONE" : "MUTED" : "TALKING";
    }

    public static /* synthetic */ String q(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "USER" : "SYSTEM" : "UNKNOWN";
    }

    public static /* synthetic */ String r(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "SET_SHOWCASE" : "SET" : "POPULAR" : "FAVORITE" : "RECENT";
    }

    public static /* synthetic */ String s(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "LOTTIE" : "LIVE" : "STATIC" : "UNKNOWN";
    }

    public static /* synthetic */ String t(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "BOT_COMMAND_DESCRIPTION" : "BOT_COMMAND" : "BOT_TAG" : "CONTACT";
    }
}
