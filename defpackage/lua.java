package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class lua implements jt0 {
    public static final /* synthetic */ pz4 X;
    public static final lua b;
    public static final lua c;
    public static final /* synthetic */ lua[] o;
    public final String a;

    static {
        lua luaVar = new lua("FORWARD", 0, "forward");
        b = luaVar;
        lua luaVar2 = new lua("EDIT_FOLDER", 1, "edit_folder");
        lua luaVar3 = new lua("EXTERNAL_SHARE", 2, "external_share");
        c = luaVar3;
        lua[] luaVarArr = {luaVar, luaVar2, luaVar3, new lua("PICK_MEMBERS", 3, "pick_members")};
        o = luaVarArr;
        X = new pz4(luaVarArr);
    }

    public lua(String str, int i, String str2) {
        this.a = str2;
    }

    public static lua valueOf(String str) {
        return (lua) Enum.valueOf(lua.class, str);
    }

    public static lua[] values() {
        return (lua[]) o.clone();
    }

    @Override // defpackage.jt0
    public final Object a(String str) {
        lua luaVar;
        Iterator it = X.iterator();
        do {
            u1 u1Var = (u1) it;
            if (!u1Var.hasNext()) {
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
            luaVar = (lua) u1Var.next();
        } while (!hhd.f(luaVar.a, this.a));
        return luaVar;
    }
}
