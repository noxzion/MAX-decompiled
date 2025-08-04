package defpackage;

import android.util.Rational;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class d15 implements Comparator {
    public static final t13 c = new t13(16);
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ d15(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iB;
        int iB2;
        switch (this.a) {
            case 0:
                dc9 dc9Var = (dc9) this.b;
                int i = Integer.MAX_VALUE;
                int i2 = (obj == null || (iB2 = dc9Var.b(obj)) < 0) ? Integer.MAX_VALUE : dc9Var.c[iB2];
                if (obj2 != null && (iB = dc9Var.b(obj2)) >= 0) {
                    i = dc9Var.c[iB];
                }
                return hhd.o(i2, i);
            case 1:
                Map map = (Map) this.b;
                return gp0.f((Long) map.get((le1) obj), (Long) map.get((le1) obj2));
            case 2:
                bv6 bv6Var = (bv6) this.b;
                yk7 yk7Var = (yk7) bv6Var.F0.get(((o46) obj2).a);
                Long lValueOf = yk7Var != null ? Long.valueOf(yk7Var.X) : null;
                yk7 yk7Var2 = (yk7) bv6Var.F0.get(((o46) obj).a);
                return gp0.f(lValueOf, yk7Var2 != null ? Long.valueOf(yk7Var2.X) : null);
            case 3:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int iCompareTo = Boolean.valueOf(materialButton.G0).compareTo(Boolean.valueOf(materialButton2.G0));
                if (iCompareTo != 0) {
                    return iCompareTo;
                }
                int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (iCompareTo2 != 0) {
                    return iCompareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) this.b;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            default:
                Rational rational = (Rational) obj2;
                float fFloatValue = ((Rational) obj).floatValue();
                Rational rational2 = (Rational) this.b;
                float fFloatValue2 = rational2.floatValue();
                float f = fFloatValue > fFloatValue2 ? fFloatValue2 / fFloatValue : fFloatValue / fFloatValue2;
                float fFloatValue3 = rational.floatValue();
                float fFloatValue4 = rational2.floatValue();
                return Float.compare(fFloatValue3 > fFloatValue4 ? fFloatValue4 / fFloatValue3 : fFloatValue3 / fFloatValue4, f);
        }
    }

    public d15(List list) {
        this.a = 0;
        ete.g(1, c);
        dc9 dc9Var = new dc9(list.size());
        Iterator it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                p23.G();
                throw null;
            }
            dc9Var.d(i, it.next());
            i = i2;
        }
        this.b = dc9Var;
    }
}
