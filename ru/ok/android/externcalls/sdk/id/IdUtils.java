package ru.ok.android.externcalls.sdk.id;

import defpackage.ez3;
import defpackage.kl;
import defpackage.mj0;
import defpackage.nj0;
import ru.ok.android.externcalls.sdk.api.InternalIdResponse;

/* loaded from: classes2.dex */
public final class IdUtils {
    private IdUtils() {
        throw new AssertionError("utility class");
    }

    public static nj0 resolveInternalRequest(String str, boolean z) {
        mj0 mj0VarR = ez3.R("vchat.getOkIdByExternalId");
        mj0VarR.b = kl.c;
        mj0VarR.b("externalId", str);
        mj0VarR.c("anonym", z);
        return mj0VarR.a(InternalIdResponse.PARSER);
    }
}
