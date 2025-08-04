package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.graphics.Rect;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Provider;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes.dex */
public final class hk9 implements j26, of3, swe, y03, m06, Provider, s1e, gu3 {
    public static hk9 b;
    public final /* synthetic */ int a;
    public static final hk9 c = new hk9(1);
    public static final hk9 o = new hk9(2);
    public static final hk9 X = new hk9(3);
    public static final hk9 Y = new hk9(4);
    public static final hk9 Z = new hk9(5);

    public /* synthetic */ hk9(int i) {
        this.a = i;
    }

    public static hk9 f(Context context, int i) {
        e07.j("Cannot create a CalendarItemStyle with a styleResId of 0", i != 0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, xvb.MaterialCalendarItem);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(xvb.MaterialCalendarItem_android_insetLeft, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xvb.MaterialCalendarItem_android_insetTop, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xvb.MaterialCalendarItem_android_insetRight, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(xvb.MaterialCalendarItem_android_insetBottom, 0));
        ColorStateList colorStateListI = wx3.i(context, typedArrayObtainStyledAttributes, xvb.MaterialCalendarItem_itemFillColor);
        ColorStateList colorStateListI2 = wx3.i(context, typedArrayObtainStyledAttributes, xvb.MaterialCalendarItem_itemTextColor);
        ColorStateList colorStateListI3 = wx3.i(context, typedArrayObtainStyledAttributes, xvb.MaterialCalendarItem_itemStrokeColor);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(xvb.MaterialCalendarItem_itemStrokeWidth, 0);
        ead eadVarC = ead.a(context, typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendarItem_itemShapeAppearance, 0), typedArrayObtainStyledAttributes.getResourceId(xvb.MaterialCalendarItem_itemShapeAppearanceOverlay, 0), new a0(0)).c();
        typedArrayObtainStyledAttributes.recycle();
        return new hk9(colorStateListI, colorStateListI2, colorStateListI3, dimensionPixelSize, eadVarC, rect);
    }

    public static Path i(float f, float f2, float f3, float f4) {
        Path path = new Path();
        path.moveTo(f, f2);
        path.lineTo(f3, f4);
        return path;
    }

    @Override // defpackage.y03
    public void a() {
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        int i = v2c.g;
        udd.s("v2c", "Can't add to recents", (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 1:
                List<pa1> list = (List) obj;
                ArrayList arrayList = new ArrayList(q23.H(list, 10));
                for (pa1 pa1Var : list) {
                    arrayList.add(new oa1(pa1Var.c, pa1Var.a, pa1Var.b));
                }
                return arrayList;
            default:
                return ((OneMeRoomDatabase) obj).z();
        }
    }

    @Override // defpackage.s1e
    public boolean b(xu5 xu5Var) {
        return false;
    }

    @Override // defpackage.y03
    public void c(String str) {
    }

    @Override // defpackage.y03
    public void close() {
    }

    @Override // defpackage.s1e
    public u1e d(xu5 xu5Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // defpackage.s1e
    public int e(xu5 xu5Var) {
        return 1;
    }

    public HashMap g(Object obj) throws SecurityException {
        ConcurrentHashMap concurrentHashMap = ek.a;
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map map2 = (Map) ek.a.get(cls);
        Map map3 = map2;
        if (map2 == null) {
            HashMap map4 = new HashMap();
            ek.a(cls, map4, new HashMap());
            map3 = map4;
        }
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                map.put(entry.getKey(), new x05(obj, (Method) entry.getValue()));
            }
        }
        return map;
    }

    @Override // javax.inject.Provider
    public Object get() {
        return Integer.valueOf(fnc.o);
    }

    public HashMap h(Object obj) throws SecurityException {
        ConcurrentHashMap concurrentHashMap = ek.a;
        Class<?> cls = obj.getClass();
        HashMap map = new HashMap();
        Map map2 = (Map) ek.b.get(cls);
        Map map3 = map2;
        if (map2 == null) {
            HashMap map4 = new HashMap();
            ek.a(cls, new HashMap(), map4);
            map3 = map4;
        }
        if (!map3.isEmpty()) {
            for (Map.Entry entry : map3.entrySet()) {
                HashSet hashSet = new HashSet();
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    hashSet.add(new m05(obj, (Method) it.next()));
                }
                map.put(entry.getKey(), hashSet);
            }
        }
        return map;
    }

    public ch7 j(kc8 kc8Var, ic8 ic8Var, List list) {
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            l68 l68VarA = (l68) it.next();
            a68 a68Var = l68VarA.b;
            if (a68Var != null) {
                q58 q58VarA = l68VarA.a();
                q58VarA.g = kjd.K(a68Var.a, l68VarA).toString();
                l68VarA = q58VarA.a();
            }
            arrayList.add(l68VarA);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((l68) it2.next()).b == null) {
                UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                yr6 yr6Var = new yr6();
                yr6Var.m(unsupportedOperationException);
                return yr6Var;
            }
        }
        return swb.A(arrayList);
    }

    public hk9(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i, ead eadVar, Rect rect) {
        this.a = 7;
        e07.m(rect.left);
        e07.m(rect.top);
        e07.m(rect.right);
        e07.m(rect.bottom);
    }
}
