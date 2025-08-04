package defpackage;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class qze {
    public static final long b = TimeUnit.HOURS.toSeconds(1);
    public static final Pattern c = Pattern.compile("\\AA[\\w-]{38}\\z");
    public static qze d;
    public final dr9 a;

    public qze(dr9 dr9Var) {
        this.a = dr9Var;
    }

    public final boolean a(ha0 ha0Var) {
        if (TextUtils.isEmpty(ha0Var.c)) {
            return true;
        }
        long j = ha0Var.f + ha0Var.e;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.a.getClass();
        return j < timeUnit.toSeconds(System.currentTimeMillis()) + b;
    }
}
