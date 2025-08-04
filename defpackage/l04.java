package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class l04 implements Comparable, Serializable {
    public final Integer X;
    public final Integer Y;
    public final Integer Z;
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer o;
    public int w0;

    public l04(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.a = num;
        this.b = num2;
        this.c = num3;
        this.o = num4;
        this.X = num5;
        this.Y = num6;
        this.Z = num7;
        d(1, 9999, num, "Year");
        d(1, 12, this.b, "Month");
        d(1, 31, this.c, "Day");
        d(0, 23, this.o, "Hour");
        d(0, 59, this.X, "Minute");
        d(0, 59, this.Y, "Second");
        d(0, 999999999, this.Z, "Nanosecond");
        Integer num8 = this.a;
        Integer num9 = this.b;
        Integer num10 = this.c;
        Object[] objArr = {num8, num9, num10};
        for (int i = 0; i < 3; i++) {
            if (objArr[i] == null) {
                return;
            }
        }
        if (num10.intValue() <= i(num8, num9).intValue()) {
            return;
        }
        throw new o83("The day-of-the-month value '" + num10 + "' exceeds the number of days in the month: " + i(num8, num9), 1);
    }

    public static void a(String str, Object obj, StringBuilder sb) {
        StringBuilder sbN = me4.n(str, ":");
        sbN.append(String.valueOf(obj));
        sbN.append(" ");
        sb.append(sbN.toString());
    }

    public static void d(int i, int i2, Integer num, String str) {
        if (num != null) {
            if (num.intValue() < i || num.intValue() > i2) {
                throw new o83(str + " is not in the range " + i + ".." + i2 + ". Value is:" + num, 1);
            }
        }
    }

    public static l04 g(long j, TimeZone timeZone) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.setTimeInMillis(j);
        return new l04(Integer.valueOf(gregorianCalendar.get(1)), Integer.valueOf(gregorianCalendar.get(2) + 1), Integer.valueOf(gregorianCalendar.get(5)), Integer.valueOf(gregorianCalendar.get(11)), Integer.valueOf(gregorianCalendar.get(12)), Integer.valueOf(gregorianCalendar.get(13)), Integer.valueOf(gregorianCalendar.get(14) * 1000000));
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
    
        r4 = 29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Integer i(java.lang.Integer r4, java.lang.Integer r5) {
        /*
            if (r4 == 0) goto Ld3
            if (r5 == 0) goto Ld3
            int r0 = r5.intValue()
            r1 = 1
            r2 = 31
            if (r0 != r1) goto L13
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        L13:
            int r0 = r5.intValue()
            r1 = 2
            r3 = 4
            if (r0 != r1) goto L3e
            int r5 = r4.intValue()
            int r5 = r5 % 100
            if (r5 != 0) goto L2c
            int r4 = r4.intValue()
            int r4 = r4 % 400
            if (r4 != 0) goto L36
            goto L33
        L2c:
            int r4 = r4.intValue()
            int r4 = r4 % r3
            if (r4 != 0) goto L36
        L33:
            r4 = 29
            goto L38
        L36:
            r4 = 28
        L38:
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto Ld4
        L3e:
            int r4 = r5.intValue()
            r0 = 3
            if (r4 != r0) goto L4b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        L4b:
            int r4 = r5.intValue()
            r0 = 30
            if (r4 != r3) goto L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto Ld4
        L59:
            int r4 = r5.intValue()
            r1 = 5
            if (r4 != r1) goto L66
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        L66:
            int r4 = r5.intValue()
            r1 = 6
            if (r4 != r1) goto L72
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto Ld4
        L72:
            int r4 = r5.intValue()
            r1 = 7
            if (r4 != r1) goto L7e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        L7e:
            int r4 = r5.intValue()
            r1 = 8
            if (r4 != r1) goto L8b
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        L8b:
            int r4 = r5.intValue()
            r1 = 9
            if (r4 != r1) goto L98
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto Ld4
        L98:
            int r4 = r5.intValue()
            r1 = 10
            if (r4 != r1) goto La5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        La5:
            int r4 = r5.intValue()
            r1 = 11
            if (r4 != r1) goto Lb2
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto Ld4
        Lb2:
            int r4 = r5.intValue()
            r0 = 12
            if (r4 != r0) goto Lbf
            java.lang.Integer r4 = java.lang.Integer.valueOf(r2)
            goto Ld4
        Lbf:
            java.lang.AssertionError r4 = new java.lang.AssertionError
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Month is out of range 1..12:"
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r5 = r0.toString()
            r4.<init>(r5)
            throw r4
        Ld3:
            r4 = 0
        Ld4:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l04.i(java.lang.Integer, java.lang.Integer):java.lang.Integer");
    }

    public final String b() {
        if (n(1) && m(2, 3, 4, 5, 6, 7)) {
            return "YYYY";
        }
        if (n(1, 2) && m(3, 4, 5, 6, 7)) {
            return "YYYY-MM";
        }
        if (n(1, 2, 3) && m(4, 5, 6, 7)) {
            return "YYYY-MM-DD";
        }
        if (n(1, 2, 3, 4) && m(5, 6, 7)) {
            return "YYYY-MM-DD hh";
        }
        if (n(1, 2, 3, 4, 5) && m(6, 7)) {
            return "YYYY-MM-DD hh:mm";
        }
        if (n(1, 2, 3, 4, 5, 6) && m(7)) {
            return "YYYY-MM-DD hh:mm:ss";
        }
        if (n(1, 2, 3, 4, 5, 6, 7)) {
            return "YYYY-MM-DD hh:mm:ss.fffffffff";
        }
        if (m(1, 2, 3) && n(4, 5, 6, 7)) {
            return "hh:mm:ss.fffffffff";
        }
        if (m(1, 2, 3, 7) && n(4, 5, 6)) {
            return "hh:mm:ss";
        }
        if (m(1, 2, 3, 6, 7) && n(4, 5)) {
            return "hh:mm";
        }
        return null;
    }

    public final int c() {
        int iIntValue = this.a.intValue();
        int iIntValue2 = (this.b.intValue() - 14) / 12;
        return (((((((r1 - 2) - (iIntValue2 * 12)) * 367) / 12) + ((((iIntValue + 4800) + iIntValue2) * 1461) / 4)) - (((((iIntValue + 4900) + iIntValue2) / 100) * 3) / 4)) + this.c.intValue()) - 32075;
    }

    @Override // java.lang.Comparable
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l04 l04Var) {
        if (this == l04Var) {
            return 0;
        }
        l04Var.getClass();
        int iE = gp0.e(this.a, l04Var.a);
        if (iE != 0) {
            return iE;
        }
        int iE2 = gp0.e(this.b, l04Var.b);
        if (iE2 != 0) {
            return iE2;
        }
        int iE3 = gp0.e(this.c, l04Var.c);
        if (iE3 != 0) {
            return iE3;
        }
        int iE4 = gp0.e(this.o, l04Var.o);
        if (iE4 != 0) {
            return iE4;
        }
        int iE5 = gp0.e(this.X, l04Var.X);
        if (iE5 != 0) {
            return iE5;
        }
        int iE6 = gp0.e(this.Y, l04Var.Y);
        if (iE6 != 0) {
            return iE6;
        }
        int iE7 = gp0.e(this.Z, l04Var.Z);
        if (iE7 != 0) {
            return iE7;
        }
        return 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        throw new java.lang.IllegalArgumentException("This method does not currently support arrays.");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean equals(java.lang.Object r7) {
        /*
            r6 = this;
            if (r6 != r7) goto L5
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L11
        L5:
            java.lang.Class<l04> r0 = defpackage.l04.class
            boolean r0 = r0.isInstance(r7)
            if (r0 != 0) goto L10
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L11
        L10:
            r0 = 0
        L11:
            if (r0 != 0) goto L61
            l04 r7 = (defpackage.l04) r7
            r7.getClass()
            java.lang.Object[] r6 = r6.j()
            java.lang.Object[] r7 = r7.j()
            r0 = 0
            r1 = r0
        L22:
            r2 = 7
            r3 = 1
            if (r1 >= r2) goto L5c
            r2 = r6[r1]
            r4 = r7[r1]
            if (r2 == 0) goto L36
            java.lang.Class r5 = r2.getClass()
            boolean r5 = r5.isArray()
            if (r5 != 0) goto L43
        L36:
            if (r4 == 0) goto L4b
            java.lang.Class r5 = r4.getClass()
            boolean r5 = r5.isArray()
            if (r5 != 0) goto L43
            goto L4b
        L43:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "This method does not currently support arrays."
            r6.<init>(r7)
            throw r6
        L4b:
            if (r2 != 0) goto L52
            if (r4 != 0) goto L50
            goto L56
        L50:
            r3 = r0
            goto L56
        L52:
            boolean r3 = r2.equals(r4)
        L56:
            if (r3 != 0) goto L59
            goto L5d
        L59:
            int r1 = r1 + 1
            goto L22
        L5c:
            r0 = r3
        L5d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L61:
            boolean r6 = r0.booleanValue()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l04.equals(java.lang.Object):boolean");
    }

    public final void f() {
        if (!n(1, 2, 3)) {
            throw new o83("DateTime does not include year/month/day.", 2);
        }
    }

    public final long h(TimeZone timeZone) {
        Integer num = this.a;
        Integer num2 = this.b;
        Integer num3 = this.c;
        Integer num4 = this.o;
        int iIntValue = num4 == null ? 0 : num4.intValue();
        Integer num5 = this.X;
        int iIntValue2 = num5 == null ? 0 : num5.intValue();
        Integer num6 = this.Y;
        int iIntValue3 = num6 == null ? 0 : num6.intValue();
        Integer num7 = this.Z;
        int iIntValue4 = num7 != null ? num7.intValue() : 0;
        GregorianCalendar gregorianCalendar = new GregorianCalendar(timeZone);
        gregorianCalendar.set(1, num.intValue());
        gregorianCalendar.set(2, num2.intValue() - 1);
        gregorianCalendar.set(5, num3.intValue());
        gregorianCalendar.set(11, iIntValue);
        gregorianCalendar.set(12, iIntValue2);
        gregorianCalendar.set(13, iIntValue3);
        gregorianCalendar.set(14, iIntValue4 / 1000000);
        return gregorianCalendar.getTimeInMillis();
    }

    public final int hashCode() {
        if (this.w0 == 0) {
            Object[] objArrJ = j();
            int iU = 23;
            for (int i = 0; i < 7; i++) {
                iU = gp0.u(iU, objArrJ[i]);
            }
            this.w0 = iU;
        }
        return this.w0;
    }

    public final Object[] j() {
        return new Object[]{this.a, this.b, this.c, this.o, this.X, this.Y, this.Z};
    }

    public final int k() {
        Integer num = this.Y;
        int iIntValue = num != null ? num.intValue() : 0;
        Integer num2 = this.X;
        if (num2 != null) {
            iIntValue += num2.intValue() * 60;
        }
        Integer num3 = this.o;
        return num3 != null ? iIntValue + (num3.intValue() * 3600) : iIntValue;
    }

    public final l04 l(Integer num) {
        f();
        f();
        int iIntValue = num.intValue() + c() + 68569;
        int i = (iIntValue * 4) / 146097;
        int i2 = iIntValue - (((146097 * i) + 3) / 4);
        int i3 = ((i2 + 1) * 4000) / 1461001;
        int i4 = (i2 - ((i3 * 1461) / 4)) + 31;
        int i5 = (i4 * 80) / 2447;
        int i6 = i5 / 11;
        l04 l04Var = new l04(Integer.valueOf(((i - 49) * 100) + i3 + i6), Integer.valueOf((i5 + 2) - (i6 * 12)), Integer.valueOf(i4 - ((i5 * 2447) / 80)), null, null, null, null);
        return new l04(l04Var.a, l04Var.b, l04Var.c, this.o, this.X, this.Y, this.Z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(int... r8) {
        /*
            r7 = this;
            int r0 = r8.length
            r1 = 1
            r2 = 0
            r4 = r1
            r3 = r2
        L5:
            if (r3 >= r0) goto L54
            r5 = r8[r3]
            r6 = 7
            if (r6 != r5) goto L16
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.Z
            if (r4 != 0) goto L14
        L12:
            r4 = r1
            goto L51
        L14:
            r4 = r2
            goto L51
        L16:
            r6 = 6
            if (r6 != r5) goto L20
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.Y
            if (r4 != 0) goto L14
            goto L12
        L20:
            r6 = 5
            if (r6 != r5) goto L2a
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.X
            if (r4 != 0) goto L14
            goto L12
        L2a:
            r6 = 4
            if (r6 != r5) goto L34
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.o
            if (r4 != 0) goto L14
            goto L12
        L34:
            r6 = 3
            if (r6 != r5) goto L3e
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.c
            if (r4 != 0) goto L14
            goto L12
        L3e:
            r6 = 2
            if (r6 != r5) goto L48
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.b
            if (r4 != 0) goto L14
            goto L12
        L48:
            if (r1 != r5) goto L51
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.a
            if (r4 != 0) goto L14
            goto L12
        L51:
            int r3 = r3 + 1
            goto L5
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l04.m(int[]):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(int... r8) {
        /*
            r7 = this;
            int r0 = r8.length
            r1 = 1
            r2 = 0
            r4 = r1
            r3 = r2
        L5:
            if (r3 >= r0) goto L54
            r5 = r8[r3]
            r6 = 7
            if (r6 != r5) goto L16
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.Z
            if (r4 == 0) goto L14
        L12:
            r4 = r1
            goto L51
        L14:
            r4 = r2
            goto L51
        L16:
            r6 = 6
            if (r6 != r5) goto L20
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.Y
            if (r4 == 0) goto L14
            goto L12
        L20:
            r6 = 5
            if (r6 != r5) goto L2a
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.X
            if (r4 == 0) goto L14
            goto L12
        L2a:
            r6 = 4
            if (r6 != r5) goto L34
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.o
            if (r4 == 0) goto L14
            goto L12
        L34:
            r6 = 3
            if (r6 != r5) goto L3e
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.c
            if (r4 == 0) goto L14
            goto L12
        L3e:
            r6 = 2
            if (r6 != r5) goto L48
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.b
            if (r4 == 0) goto L14
            goto L12
        L48:
            if (r1 != r5) goto L51
            if (r4 == 0) goto L14
            java.lang.Integer r4 = r7.a
            if (r4 == 0) goto L14
            goto L12
        L51:
            int r3 = r3 + 1
            goto L5
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l04.n(int[]):boolean");
    }

    public final String toString() {
        int i;
        Iterator it;
        Matcher matcher;
        String strSubstring;
        if (b() == null) {
            StringBuilder sb = new StringBuilder();
            a("Y", this.a, sb);
            a("M", this.b, sb);
            a("D", this.c, sb);
            a("h", this.o, sb);
            a("m", this.X, sb);
            a("s", this.Y, sb);
            a("f", this.Z, sb);
            return sb.toString().trim();
        }
        o04 o04Var = new o04(b());
        o04Var.c = new ArrayList();
        o04Var.b = new ArrayList();
        Pattern pattern = o04.d;
        String str = o04Var.a;
        Matcher matcher2 = pattern.matcher(str);
        while (true) {
            i = 1;
            if (!matcher2.find()) {
                break;
            }
            m04 m04Var = new m04();
            m04Var.a = matcher2.start();
            m04Var.b = matcher2.end() - 1;
            o04Var.c.add(m04Var);
        }
        Iterator it2 = o04.f.iterator();
        String strReplace = str;
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            Matcher matcher3 = Pattern.compile(str2).matcher(strReplace);
            while (matcher3.find()) {
                n04 n04Var = new n04();
                n04Var.a = matcher3.start();
                n04Var.b = matcher3.end() - i;
                Iterator it3 = o04Var.c.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        m04 m04Var2 = (m04) it3.next();
                        it = it2;
                        int i2 = m04Var2.a;
                        Iterator it4 = it3;
                        int i3 = n04Var.a;
                        if (i2 <= i3 && i3 <= m04Var2.b) {
                            matcher = matcher3;
                            break;
                        }
                        it2 = it;
                        it3 = it4;
                    } else {
                        it = it2;
                        String strGroup = matcher3.group();
                        if ("YYYY".equals(strGroup)) {
                            strSubstring = o04.c(this.a);
                        } else if ("YY".equals(strGroup)) {
                            String strC = o04.c(this.a);
                            strSubstring = vx3.L(strC) ? strC.substring(2) : "";
                        } else {
                            if ("MMMM".equals(strGroup)) {
                                this.b.getClass();
                                throw new IllegalArgumentException("Your date pattern requires either a Locale, or your own custom localizations for text:" + vx3.F(str));
                            }
                            if ("MMM".equals(strGroup)) {
                                this.b.getClass();
                                throw new IllegalArgumentException("Your date pattern requires either a Locale, or your own custom localizations for text:" + vx3.F(str));
                            }
                            if ("MM".equals(strGroup)) {
                                strSubstring = o04.a(o04.c(this.b));
                            } else if ("M".equals(strGroup)) {
                                strSubstring = o04.c(this.b);
                            } else if ("DD".equals(strGroup)) {
                                strSubstring = o04.a(o04.c(this.c));
                            } else if ("D".equals(strGroup)) {
                                strSubstring = o04.c(this.c);
                            } else {
                                if ("WWWW".equals(strGroup)) {
                                    f();
                                    c();
                                    throw new IllegalArgumentException("Your date pattern requires either a Locale, or your own custom localizations for text:" + vx3.F(str));
                                }
                                if ("WWW".equals(strGroup)) {
                                    f();
                                    c();
                                    throw new IllegalArgumentException("Your date pattern requires either a Locale, or your own custom localizations for text:" + vx3.F(str));
                                }
                                if ("hh".equals(strGroup)) {
                                    strSubstring = o04.a(o04.c(this.o));
                                } else if ("h".equals(strGroup)) {
                                    strSubstring = o04.c(this.o);
                                } else if ("h12".equals(strGroup)) {
                                    strSubstring = o04.c(o04.b(this.o));
                                } else if ("hh12".equals(strGroup)) {
                                    strSubstring = o04.a(o04.c(o04.b(this.o)));
                                } else {
                                    if ("a".equals(strGroup)) {
                                        this.o.getClass();
                                        throw new IllegalArgumentException("Your date pattern requires either a Locale, or your own custom localizations for text:" + vx3.F(str));
                                    }
                                    if ("mm".equals(strGroup)) {
                                        strSubstring = o04.a(o04.c(this.X));
                                    } else if ("m".equals(strGroup)) {
                                        strSubstring = o04.c(this.X);
                                    } else if ("ss".equals(strGroup)) {
                                        strSubstring = o04.a(o04.c(this.Y));
                                    } else if ("s".equals(strGroup)) {
                                        strSubstring = o04.c(this.Y);
                                    } else {
                                        if (!strGroup.startsWith("f")) {
                                            throw new IllegalArgumentException("Unknown token in date formatting pattern: ".concat(strGroup));
                                        }
                                        if (!o04.e.matcher(strGroup).matches()) {
                                            throw new IllegalArgumentException("Unknown token in date formatting pattern: ".concat(strGroup));
                                        }
                                        String strC2 = o04.c(this.Z);
                                        while (true) {
                                            matcher = matcher3;
                                            if (strC2.length() >= 9) {
                                                break;
                                            }
                                            strC2 = "0".concat(strC2);
                                            matcher3 = matcher;
                                        }
                                        int length = strGroup.length();
                                        strSubstring = (!vx3.L(strC2) || strC2.length() < length) ? strC2 : strC2.substring(0, length);
                                        n04Var.c = strSubstring;
                                        o04Var.b.add(n04Var);
                                    }
                                }
                            }
                        }
                        matcher = matcher3;
                        n04Var.c = strSubstring;
                        o04Var.b.add(n04Var);
                    }
                }
                it2 = it;
                matcher3 = matcher;
                i = 1;
            }
            Iterator it5 = it2;
            StringBuilder sb2 = new StringBuilder();
            for (int i4 = 1; i4 <= str2.length(); i4++) {
                sb2.append("@");
            }
            strReplace = strReplace.replace(str2, sb2.toString());
            it2 = it5;
            i = 1;
        }
        StringBuilder sb3 = new StringBuilder();
        int i5 = 0;
        while (i5 < str.length()) {
            String strSubstring2 = str.substring(i5, i5 + 1);
            Iterator it6 = o04Var.b.iterator();
            n04 n04Var2 = null;
            while (it6.hasNext()) {
                n04 n04Var3 = (n04) it6.next();
                if (n04Var3.a == i5) {
                    n04Var2 = n04Var3;
                }
            }
            if (n04Var2 != null) {
                sb3.append(n04Var2.c);
                i5 = n04Var2.b;
            } else if (!"|".equals(strSubstring2)) {
                sb3.append(strSubstring2);
            }
            i5++;
        }
        return sb3.toString();
    }
}
