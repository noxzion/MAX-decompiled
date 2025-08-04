package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class dhe {
    public static final String[] b;
    public static final rt0 c;
    public static final rt0 d;
    public final t97 a;

    static {
        Pattern.compile("#u([0-9a-f]{2,16})(#\\d+:\\d+)?s#");
        b = new String[]{"B", "kB", "MB", "GB", "TB"};
        c = new rt0(9);
        d = new rt0(10);
    }

    public dhe(t97 t97Var) {
        this.a = t97Var;
    }

    public static CharSequence a(String str, tf3 tf3Var, w6a w6aVar, boolean z) {
        String strD = tf3Var.d();
        int iIndexOf = str.indexOf(strD);
        if (iIndexOf < 0) {
            return str;
        }
        int length = strD.length() + iIndexOf;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (!z) {
            if (w6aVar.f == -1) {
                r7e r7eVar = wce.a0;
                w6aVar.f = fja.E(w6aVar.a).t;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(w6aVar.f), iIndexOf, length, 33);
            spannableStringBuilder.setSpan(new zh3(tf3Var.n()), iIndexOf, length, 33);
        }
        w6aVar.c(spannableStringBuilder, tf3Var.u(), z, length);
        return spannableStringBuilder;
    }

    public static SpannableStringBuilder b(String str, t00 t00Var, tf3 tf3Var, w6a w6aVar, di3 di3Var, boolean z) {
        int iIndexOf;
        bs bsVar = new bs(0);
        bsVar.add(Long.valueOf(tf3Var.n()));
        bsVar.addAll(t00Var.c);
        bsVar.add(Long.valueOf(t00Var.b));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (w6aVar.f == -1) {
            r7e r7eVar = wce.a0;
            w6aVar.f = fja.E(w6aVar.a).t;
        }
        int i = w6aVar.f;
        ur urVar = new ur(bsVar);
        while (urVar.hasNext()) {
            Long l = (Long) urVar.next();
            tf3 tf3VarI = di3Var.i(l.longValue(), true);
            String strD = tf3VarI.d();
            if (!r1g.p(strD) && (iIndexOf = spannableStringBuilder.toString().indexOf(strD)) >= 0) {
                int length = strD.length() + iIndexOf;
                if (!z) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(i), iIndexOf, length, 33);
                    spannableStringBuilder.setSpan(new zh3(l.longValue()), iIndexOf, length, 33);
                }
                w6aVar.c(spannableStringBuilder, tf3VarI.u(), z, length);
            }
        }
        return spannableStringBuilder;
    }

    public static String c(Context context, Integer num, boolean z, r3e r3eVar) {
        if (num == null) {
            return "";
        }
        String strI = z ? wn6.i(" ", context.getString(whc.a), " ") : "";
        if (num.intValue() > 1) {
            strI = strI + num + " ";
        }
        StringBuilder sbL = hr1.l(strI);
        sbL.append((String) r3eVar.get());
        return sbL.toString();
    }

    public static String d(String str, String str2) {
        return me4.i(str, " ", str2);
    }

    public static String e(String str) {
        if (r1g.p(str)) {
            return str;
        }
        if (str.length() == 1) {
            return str.toUpperCase();
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    public static String g(Context context, boolean z, boolean z2) {
        String string = z2 ? context.getString(avb.tt_audio) : "";
        return z ? d("🎤", string) : p0e.I(string);
    }

    public static String h(Context context, vo8 vo8Var, boolean z, boolean z2, long j) {
        String string;
        o00 o00VarD = vo8Var.d();
        if (o00VarD == null) {
            return "";
        }
        boolean z3 = vo8Var.Y != j;
        boolean z4 = z3 && (o00VarD.c() || o00VarD.a());
        boolean z5 = o00VarD.d == 4 || (!z3 && o00VarD.a());
        boolean z6 = o00VarD.c == 2;
        if (z5 && z6) {
            string = z2 ? context.getString(avb.tt_call_outgoing_canceled_video_cap) : context.getString(avb.tt_call_outgoing_canceled_video);
        } else if (z5) {
            string = z2 ? context.getString(avb.tt_call_outgoing_canceled_audio_cap) : context.getString(avb.tt_call_outgoing_canceled_audio);
        } else if (z4 && z6) {
            string = z2 ? context.getString(avb.tt_call_missed_audio_cap) : context.getString(avb.tt_call_missed_audio);
        } else if (z4) {
            string = z2 ? context.getString(avb.tt_call_missed_audio_cap) : context.getString(avb.tt_call_missed_audio);
        } else if (z3 && z6) {
            StringBuilder sbL = hr1.l(z2 ? context.getString(avb.tt_call_incoming_video_cap) : context.getString(avb.tt_call_incoming_video));
            sbL.append(i(o00VarD));
            string = sbL.toString();
        } else if (z3) {
            StringBuilder sbL2 = hr1.l(z2 ? context.getString(avb.tt_call_incoming_audio_cap) : context.getString(avb.tt_call_incoming_audio));
            sbL2.append(i(o00VarD));
            string = sbL2.toString();
        } else if (z6) {
            StringBuilder sbL3 = hr1.l(z2 ? context.getString(avb.tt_call_outgoing_video_cap) : context.getString(avb.tt_call_outgoing_video));
            sbL3.append(i(o00VarD));
            string = sbL3.toString();
        } else {
            StringBuilder sbL4 = hr1.l(z2 ? context.getString(avb.tt_call_outgoing_audio_cap) : context.getString(avb.tt_call_outgoing_audio));
            sbL4.append(i(o00VarD));
            string = sbL4.toString();
        }
        return z ? d("📞", string) : string;
    }

    public static String i(o00 o00Var) {
        long j = o00Var.e;
        return j == 0 ? "" : " ".concat(d8.a(j));
    }

    public static String j(Context context, q00 q00Var, zf3 zf3Var, boolean z, boolean z2) {
        String string;
        try {
            string = n06.o(zf3Var.b(q00Var), q00Var);
        } catch (Exception unused) {
            string = null;
        }
        if (r1g.p(string)) {
            string = context.getString(avb.tt_contact);
        } else if (!z2) {
            string = context.getString(avb.tt_contact_with_name, string);
        }
        return z ? d("👤", string) : p0e.I(string);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x029d  */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v23, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v30, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v36, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v46, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v47, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v49, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v52 */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v56, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r0v71 */
    /* JADX WARN: Type inference failed for: r0v72 */
    /* JADX WARN: Type inference failed for: r0v73 */
    /* JADX WARN: Type inference failed for: r0v74 */
    /* JADX WARN: Type inference failed for: r0v75 */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77 */
    /* JADX WARN: Type inference failed for: r0v78 */
    /* JADX WARN: Type inference failed for: r0v79 */
    /* JADX WARN: Type inference failed for: r0v80 */
    /* JADX WARN: Type inference failed for: r0v82 */
    /* JADX WARN: Type inference failed for: r0v83 */
    /* JADX WARN: Type inference failed for: r0v84 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r0v87 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.CharSequence k(android.content.Context r18, defpackage.w6a r19, defpackage.di3 r20, boolean r21, defpackage.vo8 r22, defpackage.tf3 r23, boolean r24, boolean r25, long r26) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.dhe.k(android.content.Context, w6a, di3, boolean, vo8, tf3, boolean, boolean, long):java.lang.CharSequence");
    }

    public static String l(Context context, tf3 tf3Var, boolean z, boolean z2, boolean z3, t00 t00Var) {
        s00 s00Var = t00Var.a;
        int iOrdinal = s00Var.ordinal();
        if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
            return "";
        }
        s00 s00Var2 = s00.c;
        if (!z && !z3) {
            return s00Var == s00Var2 ? p(context, tf3Var, z2, avb.tt_control_you_add_user, avb.tt_control_user_add_m, avb.tt_control_user_add_f, avb.tt_control_user_add) : p(context, tf3Var, z2, avb.tt_control_you_remove_user, avb.tt_control_user_remove_m, avb.tt_control_user_remove_f, avb.tt_control_user_remove);
        }
        if (s00Var == s00Var2 || s00Var == s00.b) {
            return p(context, tf3Var, false, 0, avb.tt_control_user_add_you_m, avb.tt_control_user_add_you_f, avb.tt_control_user_add_you);
        }
        int i = avb.tt_control_user_remove_you_m;
        return p(context, tf3Var, false, 0, i, avb.tt_control_user_remove_you_f, i);
    }

    public static int m(long j) {
        if (j <= 0) {
            return 0;
        }
        int iLog10 = (int) (Math.log10(j) / Math.log10(1024.0d));
        if (iLog10 > 4) {
            return 4;
        }
        return iLog10;
    }

    public static String n(String str) {
        if (r1g.p(str)) {
            return str;
        }
        String[] strArrSplit = str.trim().split("\\s");
        return strArrSplit.length > 0 ? strArrSplit[0] : str;
    }

    public static String o(Context context, int i, int i2, int i3, int i4) {
        return i == 2 ? context.getString(i2) : i == 3 ? context.getString(i3) : context.getString(i4);
    }

    public static String p(Context context, tf3 tf3Var, boolean z, int i, int i2, int i3, int i4) {
        return z ? context.getString(i) : o(context, tf3Var.a.c.l, i2, i3, i4);
    }

    public static String q(Context context, String str, boolean z, int i, String str2) {
        return z ? String.format(o(context, i, avb.tt_message_sent_dialog_m, avb.tt_message_sent_dialog_f, avb.tt_message_sent_dialog), str) : String.format(o(context, i, avb.tt_message_sent_chat_m, avb.tt_message_sent_chat_f, avb.tt_message_sent_chat), str, str2);
    }

    public static String r(Context context, boolean z, boolean z2) {
        String string = context.getString(z ? avb.tt_gif : avb.tt_photo);
        return z2 ? d("📷", string) : p0e.I(string);
    }

    public static String s(int i, int i2, Context context) {
        return String.format(context.getResources().getQuantityString(i, i2), Integer.valueOf(i2));
    }

    public static String t(Context context, boolean z) {
        String string = context.getString(avb.tt_video);
        return z ? d("🎬", string) : p0e.I(string);
    }

    public static void u(HashMap map, ahe aheVar) {
        Integer num = (Integer) map.get(aheVar);
        map.put(aheVar, num == null ? 1 : Integer.valueOf(num.intValue() + 1));
    }

    public static String v(long j, int i, boolean z, Context context) {
        if (j <= 0) {
            return "0";
        }
        double dPow = j / Math.pow(1024.0d, i);
        return me4.i(((z && i == 0) || i == 1) ? ((DecimalFormat) c.get()).format(dPow) : ((DecimalFormat) d.get()).format(dPow), " ", context != null ? i != 0 ? i != 1 ? i != 2 ? i != 3 ? i != 4 ? context.getString(avb.tt_file_size_unit_b) : context.getString(avb.tt_file_size_unit_tb) : context.getString(avb.tt_file_size_unit_gb) : context.getString(avb.tt_file_size_unit_mb) : context.getString(avb.tt_file_size_unit_kb) : context.getString(avb.tt_file_size_unit_b) : b[i]);
    }

    public static String w(long j, boolean z, Context context) {
        return j <= 0 ? "0" : v(j, m(j), z, context);
    }

    public final String f(Context context, w6a w6aVar, vo8 vo8Var, boolean z, boolean z2, boolean z3, boolean z4, long j, boolean z5) {
        ahe aheVar;
        ahe aheVar2;
        ahe aheVar3;
        boolean zM = vo8Var.m();
        jj7 jj7Var = vo8Var.D0;
        if (!zM && (jj7Var == null || ((vw6) jj7Var.b) == null)) {
            return "";
        }
        if (vo8Var.y() || vo8Var.C()) {
            j10 j10Var = j10.c;
            if (z3) {
                boolean zY = vo8Var.y();
                return (zY && vo8Var.C()) ? d("📷", context.getString(avb.tt_photo_and_video)) : zY ? r(context, jj7Var.x(j10Var).b.X, true) : t(context, true);
            }
            HashMap map = new HashMap();
            int i = 0;
            while (true) {
                int iV = jj7Var.v();
                aheVar = ahe.c;
                aheVar2 = ahe.a;
                aheVar3 = ahe.b;
                if (i >= iV) {
                    break;
                }
                o10 o10VarU = jj7Var.u(i);
                if (o10VarU.a != j10Var) {
                    u(map, aheVar);
                } else if (o10VarU.b.X) {
                    u(map, aheVar3);
                } else {
                    u(map, aheVar2);
                }
                i++;
            }
            if (map.isEmpty()) {
                return "";
            }
            StringBuilder sbL = hr1.l("" + c(context, (Integer) map.get(ahe.o), false, new x42(context, z)));
            sbL.append(c(context, (Integer) map.get(aheVar2), !r1g.p(r1), new qib(1, context, z)));
            StringBuilder sbL2 = hr1.l(sbL.toString());
            sbL2.append(c(context, (Integer) map.get(aheVar3), !r1g.p(r1), new qib(2, context, z)));
            StringBuilder sbL3 = hr1.l(sbL2.toString());
            sbL3.append(c(context, (Integer) map.get(aheVar), !r1g.p(r1), new qib(3, context, z)));
            return sbL3.toString();
        }
        if (vo8Var.s()) {
            return g(context, z, z4);
        }
        if (vo8Var.t()) {
            return h(context, vo8Var, z, true, j);
        }
        strI = null;
        strI = null;
        String strI = null;
        if (vo8Var.B()) {
            i10 i10VarJ = vo8Var.j();
            int i2 = i10VarJ.j;
            String string = w6aVar.a.getString(avb.tt_sticker);
            if (z5) {
                List list = i10VarJ.g;
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        String str = (String) it.next();
                        if (w6aVar.j.a(0, str)) {
                            strI = me4.i(str, " ", string);
                            break;
                        }
                    }
                }
                if (strI != null) {
                    return p0e.I(strI);
                }
            }
            return z ? d("🌄", string) : p0e.I(string);
        }
        if (vo8Var.A()) {
            String string2 = context.getString(z2 ? avb.tt_link_acs : avb.tt_link);
            return z ? d("🔗", string2) : p0e.I(string2);
        }
        if (vo8Var.m() && jj7Var.x(j10.x0) != null) {
            String string3 = context.getString(avb.tt_game);
            return z ? d("🎮", string3) : string3;
        }
        if (vo8Var.w()) {
            String str2 = vo8Var.g().c;
            return z ? d("📄", str2) : str2;
        }
        if (vo8Var.u()) {
            return j(context, vo8Var.e(), (zf3) this.a.getValue(), z, false);
        }
        if (vo8Var.z()) {
            String string4 = context.getString((vo8Var.z() ? jj7Var.x(j10.A0).l : null).e == 4 ? avb.tt_present_accepted : avb.tt_present);
            return z ? d("🎁", string4) : string4;
        }
        if (!vo8Var.x()) {
            return (jj7Var == null || ((vw6) jj7Var.b) == null) ? "" : context.getString(avb.tt_keyboard);
        }
        String string5 = context.getString(avb.tt_location);
        return z ? d("📍", string5) : p0e.I(string5);
    }
}
