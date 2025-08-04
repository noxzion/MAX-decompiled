package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class w6a {
    public static final /* synthetic */ int s = 0;
    public final Context a;
    public final xz9 b;
    public final i03 c;
    public final t97 d;
    public final dhe e;
    public String g;
    public Pattern h;
    public final g2b i;
    public final nu4 j;
    public final xz9 k;
    public final lhd l;
    public final g15 m;
    public final v6a n;
    public final t97 o;
    public int f = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;

    public w6a(Context context, g2b g2bVar, nu4 nu4Var, lhd lhdVar, xz9 xz9Var, g15 g15Var, t97 t97Var, dhe dheVar, v6a v6aVar, t97 t97Var2) {
        this.a = context.getApplicationContext();
        this.c = ((j2b) g2bVar).a;
        this.b = xz9Var;
        this.d = t97Var;
        this.e = dheVar;
        this.i = g2bVar;
        this.j = nu4Var;
        this.l = lhdVar;
        this.k = xz9Var;
        this.m = g15Var;
        this.n = v6aVar;
        this.o = t97Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence a(java.lang.CharSequence r17, boolean r18, boolean r19, boolean r20, java.util.List r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 465
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w6a.a(java.lang.CharSequence, boolean, boolean, boolean, java.util.List, boolean):java.lang.CharSequence");
    }

    public final CharSequence b(CharSequence charSequence, fp8 fp8Var, boolean z, boolean z2) {
        if (fp8.g.contains(fp8Var.c)) {
            return charSequence;
        }
        int i = fp8Var.d;
        int i2 = fp8Var.e;
        int i3 = i + i2;
        if (i3 > charSequence.length() || i < 0) {
            udd.R("w6a", null, "addMessageElement: can't add message element, text length: %s, from: %s, length: %s", Arrays.copyOf(new Object[]{Integer.valueOf(charSequence.length()), Integer.valueOf(i), Integer.valueOf(i2)}, 3));
            return charSequence;
        }
        if (z && charSequence.charAt(i) == '@') {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = charSequence instanceof SpannableStringBuilder ? (SpannableStringBuilder) charSequence : new SpannableStringBuilder(charSequence);
        spannableStringBuilder.setSpan(new ip8(fp8Var, this.b.a(z2)), i, i3, 33);
        return spannableStringBuilder;
    }

    public final void c(SpannableStringBuilder spannableStringBuilder, boolean z, boolean z2, int i) {
        if (z) {
            spannableStringBuilder.insert(i, "\u2060 ");
            spannableStringBuilder.setSpan(new c1f(this.a, 1, false, new un8(z2, 2)), i + 1, i + 2, 33);
        }
    }

    public final String d(long j) {
        i03 i03Var = this.c;
        sz0 sz0VarV = xs7.v(j, i03Var.m());
        Locale localeU = i03Var.u();
        String[] strArr = dhe.b;
        int iT = hr1.t(sz0VarV.b);
        Context context = this.a;
        long j2 = sz0VarV.c;
        switch (iT) {
            case 0:
                return context.getString(avb.tt_dates_right_now);
            case 1:
                return dhe.s(fsb.tt_dates_minutes_past, (int) j2, context);
            case 2:
                return dhe.s(fsb.tt_dates_hours_past, (int) j2, context);
            case 3:
                return String.format(context.getString(avb.tt_dates_yesterday_at), xs7.p(context, j2, localeU));
            case 4:
                return dhe.s(fsb.tt_dates_days_past, (int) j2, context);
            case 5:
                return dhe.s(fsb.tt_dates_weeks_past, (int) j2, context);
            case 6:
                return dhe.s(fsb.tt_dates_months_past, (int) j2, context);
            case 7:
                return xs7.w(localeU, j2, true);
            default:
                return "";
        }
    }

    public final int e() {
        if (this.q == -1) {
            this.q = (int) this.a.getResources().getDimension(yhc.b);
        }
        return this.q;
    }

    public final int f() throws Resources.NotFoundException {
        if (this.p == -1) {
            this.p = (int) (dh4.d(((j2b) this.i).c.g.getFloat("app.extra.text.size.sp", 0.0f)) + this.a.getResources().getDimension(yhc.a));
        }
        return this.p;
    }

    public final int g() throws Resources.NotFoundException {
        if (this.r == -1) {
            this.r = (int) (dh4.d(((j2b) this.i).c.g.getFloat("app.extra.text.size.sp", 0.0f)) + this.a.getResources().getDimension(yhc.c));
        }
        return this.r;
    }

    public final q1b h(CharSequence charSequence) {
        return TextUtils.isEmpty(charSequence) ? q1b.a() : new q1b(this.j.e(charSequence), ehe.d(charSequence.toString(), this));
    }

    public final q1b i(String str, ArrayList arrayList) {
        return TextUtils.isEmpty(str) ? q1b.a() : arrayList.isEmpty() ? h(str) : new q1b(j(str, arrayList, dh4.b(18)), ehe.d(str.toString(), this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    public final CharSequence j(CharSequence charSequence, List list, int i) {
        ArrayList arrayListEmptyList;
        if (TextUtils.isEmpty(charSequence)) {
            return charSequence;
        }
        boolean zA = ((rj) this.o.getValue()).a();
        nu4 nu4Var = this.j;
        if (!zA) {
            return nu4Var.b(i, charSequence);
        }
        if ((list instanceof Collection) && list.isEmpty()) {
            arrayListEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                try {
                    if (((fp8) obj).c == ep8.z0) {
                        arrayList.add(obj);
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            arrayListEmptyList = arrayList;
        }
        return arrayListEmptyList.isEmpty() ? nu4Var.b(i, charSequence) : this.n.a(charSequence, arrayListEmptyList, 1, false, i, true);
    }

    public final CharSequence k(CharSequence charSequence, List list) {
        CharSequence charSequenceA = charSequence == null ? null : this.n.a(charSequence, list, 1, true, 0, false);
        if (TextUtils.isEmpty(charSequenceA) || ek8.J(list)) {
            return charSequenceA;
        }
        CharSequence spannableStringBuilder = new SpannableStringBuilder(charSequenceA);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fp8 fp8Var = (fp8) it.next();
            if (fp8Var.c == ep8.a) {
                spannableStringBuilder = b(spannableStringBuilder, fp8Var, false, true);
            }
        }
        return spannableStringBuilder;
    }
}
