package defpackage;

/* loaded from: classes.dex */
public final class n7c {
    public static String a(v26 v26Var) {
        String string = v26Var.getClass().getGenericInterfaces()[0].toString();
        return string.startsWith("kotlin.jvm.functions.") ? string.substring(21) : string;
    }
}
