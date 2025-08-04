package defpackage;

import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class m99 implements koa {
    public static final Pattern b = Pattern.compile("^[\\p{L}\\p{N}]+$");
    public final String a;

    public m99(String str) {
        this.a = str.concat("_");
    }

    public final String a(Object obj) {
        String string = obj.toString();
        if (!b.matcher(string).matches()) {
            throw new IllegalArgumentException(rf0.h("Invalid key: ", string));
        }
        return this.a + obj;
    }
}
