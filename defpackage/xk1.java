package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import java.util.Arrays;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes.dex */
public final class xk1 {
    public final Context a;

    public xk1(Context context) {
        this.a = context;
    }

    public static String d(Long l) {
        if (l == null) {
            return null;
        }
        long jLongValue = l.longValue();
        long j = 3600;
        long j2 = jLongValue / j;
        long j3 = 60;
        long j4 = (jLongValue % j) / j3;
        long j5 = jLongValue % j3;
        return j2 > 0 ? String.format(Locale.getDefault(), "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j2), Long.valueOf(j4), Long.valueOf(j5)}, 3)) : String.format(Locale.getDefault(), "%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j4), Long.valueOf(j5)}, 2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final e41 a(ndf ndfVar) {
        Drawable drawableC;
        c41 c41Var = (c41) ndfVar;
        boolean zEquals = c41Var.equals(p31.c);
        Context context = this.a;
        if (zEquals) {
            drawableC = kjd.C(snb.check_outline_16, -855638017, context);
        } else if (c41Var.equals(q31.c)) {
            drawableC = g();
        } else if (c41Var.equals(s31.c)) {
            drawableC = kjd.C(cnb.ic_connection_fill_16, -3259817, context);
        } else {
            if (!c41Var.equals(y31.c)) {
                return null;
            }
            drawableC = kjd.C(snb.ic_microphone_off_fill_16, -855638017, context);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(context.getString(ndfVar.a));
        spannableStringBuilder.append((CharSequence) "  ");
        spannableStringBuilder.setSpan(new bi5(drawableC, (vh5) null, 6), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        return new e41(c41Var.getPriority(), spannableStringBuilder);
    }

    public final SpannableStringBuilder b(boolean z) {
        Integer numValueOf = Integer.valueOf(ftb.call_incoming_video_call);
        if (!z) {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : ftb.call_incoming_audio_call;
        Context context = this.a;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf0.h("   ", context.getString(iIntValue)));
        Drawable drawableB = gq3.b(context, n1a.U);
        drawableB.setBounds(0, 0, drawableB.getIntrinsicWidth(), drawableB.getIntrinsicHeight());
        spannableStringBuilder.setSpan(new bi5(drawableB, (vh5) null, 6), 0, 1, 33);
        return spannableStringBuilder;
    }

    public final SpannableStringBuilder c(CharSequence charSequence, boolean z, int i, boolean z2, boolean z3, boolean z4, b65 b65Var) {
        Drawable drawableC;
        if (charSequence == null) {
            return null;
        }
        if (z && (((b65Var instanceof x55) || (b65Var instanceof z55)) && z3)) {
            drawableC = g();
        } else if (z || !z2 || (b65Var instanceof x55) || (b65Var instanceof z55)) {
            Context context = this.a;
            if (!z && z4) {
                drawableC = kjd.C(cnb.ic_share_screen_20, -855638017, context);
                float f = 12;
                drawableC.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
            } else if (i == 2) {
                drawableC = kjd.C(cnb.ic_microphone_disable_12, -855638017, context);
                float f2 = 12;
                drawableC.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(f2 * dh4.c().getDisplayMetrics().density));
            } else if (i == 1) {
                gkd gkdVar = new gkd(km4.y0.n(context).g(), new hd1(2));
                float f3 = 12;
                gkdVar.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(f3 * dh4.c().getDisplayMetrics().density));
                drawableC = gkdVar;
            } else {
                drawableC = null;
            }
        } else {
            drawableC = g();
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        if (drawableC != null) {
            spannableStringBuilder.append((CharSequence) "  ");
            spannableStringBuilder.setSpan(new bi5(drawableC, (vh5) null, 6), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 17);
        }
        return spannableStringBuilder;
    }

    public final String e(boolean z, boolean z2, boolean z3, b65 b65Var) {
        Context context = this.a;
        if (!z3 && !z2 && (((b65Var instanceof x55) || (b65Var instanceof z55)) && !z)) {
            return context.getString(ftb.call_waiting);
        }
        if (((b65Var instanceof x55) || (b65Var instanceof z55)) && !z3) {
            return context.getString(ftb.call_connecting);
        }
        if (!(b65Var instanceof u55)) {
            return null;
        }
        switch (wk1.$EnumSwitchMapping$0[hr1.t(((u55) b65Var).b)]) {
            case 1:
                return context.getString(ftb.call_opponent_unavailable);
            case 2:
                return context.getString(ftb.call_opponent_unavailable_busy);
            case 3:
                return context.getString(ftb.call_opponent_failed);
            case 4:
                return context.getString(ftb.call_opponent_unavailable_privacy);
            case 5:
                return context.getString(ftb.call_opponent_failed_timout);
            case 6:
                return context.getString(ftb.call_group_was_removed_from_call);
            case 7:
                return context.getString(ftb.call_group_was_removed_from_waiting_room);
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public final SpannableStringBuilder f(boolean z, int i, CharSequence charSequence, boolean z2, boolean z3, boolean z4, boolean z5, b65 b65Var) {
        CharSequence string = charSequence;
        Context context = this.a;
        if (z || !z5) {
            if (z2 || z) {
                if (z) {
                    string = context.getString(ftb.call_me_member);
                }
            }
            return c(charSequence, z, i, z3, z4, z5, b65Var);
        }
        string = context.getString(r1a.e0, string != null ? (String) o23.X(h0e.p0(charSequence, new char[]{' '})) : null);
        charSequence = string;
        return c(charSequence, z, i, z3, z4, z5, b65Var);
    }

    public final oj7 g() {
        oj7 oj7Var = new oj7(n1a.S, -1, this.a);
        float f = 12;
        oj7Var.setBounds(0, 0, a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        return oj7Var;
    }

    public final String h(Long l, yh1 yh1Var) {
        String strD = d(l);
        if (!yh1Var.c) {
            return null;
        }
        if (yh1Var.a) {
            return strD;
        }
        int i = r1a.D1;
        qja qjaVar = yh1Var.f;
        return this.a.getString(i, qjaVar != null ? qjaVar.b.getName() : null, strD);
    }
}
