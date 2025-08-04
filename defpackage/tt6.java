package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.apache.http.HttpStatus;

/* loaded from: classes.dex */
public final class tt6 {
    public static final long l;
    public static final long m;
    public static final long n;
    public static final long o;
    public static final List p;
    public final boolean a;
    public final long b;
    public final f03 c;
    public final String d;
    public final t97 e;
    public final t97 f;
    public final SharedPreferences g;
    public final LinkedHashMap h;
    public qt6 i;
    public Integer j;
    public s16 k;

    static {
        TimeUnit timeUnit = TimeUnit.DAYS;
        l = timeUnit.toMillis(3L);
        m = timeUnit.toMillis(180L);
        n = timeUnit.toMillis(60L);
        o = timeUnit.toMillis(60L);
        p = p23.B(100, Integer.valueOf(HttpStatus.SC_MULTIPLE_CHOICES), 150, 450);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public tt6(boolean z, long j) {
        pt6 pt6Var = pt6.a;
        f03 f03Var = (f03) pt6Var.getAccessor().c(f03.class);
        Context context = (Context) pt6Var.getAccessor().c(Context.class);
        r7e r7eVarD = pt6Var.getAccessor().d(bd.class);
        r7e r7eVarD2 = pt6Var.getAccessor().d(xg9.class);
        this.a = z;
        this.b = j;
        this.c = f03Var;
        this.d = tt6.class.getName();
        this.e = r7eVarD;
        this.f = r7eVarD2;
        SharedPreferences sharedPreferences = context.getSharedPreferences("in_app_review_prefs", 0);
        this.g = sharedPreferences;
        this.h = new LinkedHashMap();
        qt6 qt6Var = null;
        String string = sharedPreferences.getString("pref_current_condition", null);
        if (string != null) {
            Iterator it = qt6.z0.iterator();
            while (true) {
                u1 u1Var = (u1) it;
                if (!u1Var.hasNext()) {
                    break;
                }
                Object next = u1Var.next();
                if (hhd.f(((qt6) next).a, string)) {
                    qt6Var = next;
                    break;
                }
            }
            qt6Var = qt6Var;
        }
        this.i = qt6Var;
    }

    public final void a() {
        Iterator it = this.h.values().iterator();
        while (it.hasNext()) {
            ((rt6) it.next()).getClass();
        }
        this.g.edit().putString("pref_current_condition", null).apply();
        this.i = null;
    }

    public final void b(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = this.g;
        if (i == 4) {
            sharedPreferences.edit().putLong("pref_last_fake_in_app_review_success_time", -1L).apply();
            sharedPreferences.edit().putLong("pref_last_fake_in_app_review_fail_time", jCurrentTimeMillis).apply();
            d(null);
        } else {
            sharedPreferences.edit().putLong("pref_last_in_app_review_time", jCurrentTimeMillis).apply();
        }
        a();
    }

    public final void c(int i, Integer num) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences sharedPreferences = this.g;
        if (i == 4) {
            sharedPreferences.edit().putLong("pref_last_fake_in_app_review_success_time", jCurrentTimeMillis).apply();
            sharedPreferences.edit().putLong("pref_last_fake_in_app_review_fail_time", -1L).apply();
            d(num);
        } else {
            sharedPreferences.edit().putLong("pref_last_in_app_review_time", jCurrentTimeMillis).apply();
        }
        a();
    }

    public final void d(Integer num) {
        Integer numD;
        qt6 qt6Var = this.i;
        if (qt6Var == null || (numD = this.j) == null) {
            return;
        }
        ht7 ht7Var = new ht7();
        f03 f03Var = this.c;
        ht7Var.put("session_id", Long.valueOf(((i03) f03Var).D()));
        if (qt6Var == qt6.x0) {
            numD = ((xg9) this.f.getValue()).d();
        }
        ht7Var.put("screen_from", numD);
        ht7Var.put("trigger", qt6Var.a);
        if (num != null) {
            ht7Var.put("mark", Integer.valueOf(num.intValue()));
        }
        ht7 ht7VarB = ht7Var.b();
        a07 a07Var = new a07();
        a07Var.c = "APP_REVIEW";
        a07Var.o = "app_review";
        a07Var.b = ((lqc) f03Var).s();
        a07Var.a = System.currentTimeMillis();
        a07Var.c(ht7VarB);
        ((bd) this.e.getValue()).j(a07Var.d());
    }

    public final void e(Integer num) {
        if (this.i == null) {
            return;
        }
        if (num == null) {
            num = ((xg9) this.f.getValue()).d();
        }
        if (o23.R(p, num)) {
            this.j = num;
            if (this.a) {
                zt6.c.P1().b(":inAppReview/fake", null);
                return;
            }
            s16 s16Var = this.k;
            if (s16Var != null) {
                s16Var.invoke();
            }
        }
    }

    public final void f(Set set, mnc mncVar) {
        qt6 qt6Var = this.i;
        String str = this.d;
        if (qt6Var != null) {
            udd.q(str, "InAppReviewConditionManager triggerCondition() currentCondition != null (" + qt6Var + ")");
            return;
        }
        i03 i03Var = (i03) this.c;
        boolean z = i03Var.g.getBoolean("app.disable_in_app_review_time_condition", false);
        SharedPreferences sharedPreferences = this.g;
        if (z) {
            udd.q(str, "InAppReviewConditionManager isTimeAllowsStartInAppReview() clientPrefs.isDisableInAppReviewTimeCondition:" + i03Var.g.getBoolean("app.disable_in_app_review_time_condition", false));
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - l < this.b) {
                udd.q(str, "InAppReviewConditionManager isTimeAllowsStartInAppReview() hadCrashInPrevious3Days");
                return;
            }
            long j = sharedPreferences.getLong("pref_last_fake_in_app_review_success_time", -1L);
            long j2 = sharedPreferences.getLong("pref_last_fake_in_app_review_fail_time", -1L);
            long j3 = sharedPreferences.getLong("pref_last_in_app_review_time", -1L);
            if ((j != -1 || j2 != -1 || j3 != -1) && ((j == -1 || jCurrentTimeMillis - j < m) && ((j2 == -1 || jCurrentTimeMillis - j2 < n) && (j3 == -1 || jCurrentTimeMillis - j3 < o)))) {
                StringBuilder sbK = hr1.k(jCurrentTimeMillis, "InAppReviewConditionManager isTimeAllowsStartInAppReview() currentTime:", ", lastSuccessfulFakeReviewTime:");
                sbK.append(j);
                hr1.s(sbK, ", lastFailedFakeReviewTime:", j2, ", lastReviewTime:");
                sbK.append(j3);
                udd.q(str, sbK.toString());
                return;
            }
        }
        Iterator it = set.iterator();
        qt6 qt6Var2 = null;
        while (it.hasNext()) {
            st6 st6Var = (st6) it.next();
            int iOrdinal = st6Var.a.ordinal();
            int i = st6Var.b;
            if (iOrdinal == 0) {
                int i2 = sharedPreferences.getInt("pref_sent_messages_count", 0) + i;
                if (i2 >= 5) {
                    sharedPreferences.edit().putInt("pref_sent_messages_count", 0).apply();
                    qt6Var2 = st6Var.a;
                } else {
                    sharedPreferences.edit().putInt("pref_sent_messages_count", i2).apply();
                    udd.q(str, "InAppReviewConditionManager isConditionAllowsStartInAppReview() triggeredCondition:" + st6Var + ", sentMessagesCount:" + i2);
                }
            } else if (iOrdinal == 3) {
                int i3 = sharedPreferences.getInt("pref_reactions_count", 0) + i;
                if (i3 >= 2) {
                    sharedPreferences.edit().putInt("pref_reactions_count", 0).apply();
                    qt6Var2 = st6Var.a;
                } else {
                    sharedPreferences.edit().putInt("pref_reactions_count", i3).apply();
                    udd.q(str, "InAppReviewConditionManager isConditionAllowsStartInAppReview() triggeredCondition:" + st6Var + ", addedReactionsCount:" + i3);
                }
            } else if (iOrdinal == 4) {
                int i4 = sharedPreferences.getInt("pref_sent_stickers_count", 0) + i;
                if (i4 >= 3) {
                    sharedPreferences.edit().putInt("pref_sent_stickers_count", 0).apply();
                    qt6Var2 = st6Var.a;
                } else {
                    sharedPreferences.edit().putInt("pref_sent_stickers_count", i4).apply();
                    udd.q(str, "InAppReviewConditionManager isConditionAllowsStartInAppReview() triggeredCondition:" + st6Var + ", sentStickersCount:" + i4);
                }
            } else if (iOrdinal != 5) {
                if (iOrdinal == 6) {
                    int i5 = sharedPreferences.getInt("pref_made_pin_count", 0) + i;
                    if (i5 >= 2) {
                        sharedPreferences.edit().putInt("pref_made_pin_count", 0).apply();
                    } else {
                        sharedPreferences.edit().putInt("pref_made_pin_count", i5).apply();
                        udd.q(str, "InAppReviewConditionManager isConditionAllowsStartInAppReview() triggeredCondition:" + st6Var + ", madePinCount:" + i5);
                    }
                }
                qt6Var2 = st6Var.a;
            } else {
                int i6 = sharedPreferences.getInt("pref_created_group_chats_count", 0) + i;
                if (i6 >= 2) {
                    sharedPreferences.edit().putInt("pref_created_group_chats_count", 0).apply();
                    qt6Var2 = st6Var.a;
                } else {
                    sharedPreferences.edit().putInt("pref_created_group_chats_count", i6).apply();
                    udd.q(str, "InAppReviewConditionManager isConditionAllowsStartInAppReview() triggeredCondition:" + st6Var + ", createdGroupChatsCount:" + i6);
                }
            }
        }
        if (qt6Var2 == null || ((rt6) this.h.get(qt6Var2)) == null) {
            return;
        }
        this.i = qt6Var2;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        qt6 qt6Var3 = this.i;
        editorEdit.putString("pref_current_condition", qt6Var3 != null ? qt6Var3.a : null).apply();
        e(Integer.valueOf(mncVar.a));
    }
}
