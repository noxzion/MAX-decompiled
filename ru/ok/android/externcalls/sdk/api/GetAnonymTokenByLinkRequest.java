package ru.ok.android.externcalls.sdk.api;

import android.net.Uri;
import defpackage.b0;
import defpackage.el;
import defpackage.h67;
import defpackage.kl;
import defpackage.ll;
import defpackage.m67;
import defpackage.oa2;
import defpackage.sl;
import defpackage.xk;
import defpackage.yc5;
import defpackage.yk;
import java.io.IOException;
import ru.ok.android.api.core.ApiInvocationException;
import ru.ok.android.api.json.JsonParseException;

/* loaded from: classes2.dex */
public class GetAnonymTokenByLinkRequest extends b0 implements yk {
    private static final h67 PARSER = new yc5(20);
    public final String joinLink;
    public final String name;

    public static final class Response {
        public final String token;
        public final String uid;

        public Response(String str, String str2) {
            this.uid = str;
            this.token = str2;
        }
    }

    public GetAnonymTokenByLinkRequest(String str, String str2) {
        this.joinLink = str;
        this.name = str2;
    }

    public static boolean isAuthRequired(ApiInvocationException apiInvocationException) {
        return apiInvocationException.a == 457;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Response lambda$static$0(m67 m67Var) throws JsonParseException, IOException {
        m67Var.s();
        String strH = null;
        String strH2 = null;
        while (m67Var.hasNext()) {
            String strT = m67Var.T();
            strT.getClass();
            if (strT.equals("uid")) {
                strH = m67Var.H();
            } else if (strT.equals(ApiProtocol.KEY_TOKEN)) {
                strH2 = m67Var.H();
            } else {
                m67Var.z();
            }
        }
        m67Var.q();
        return new Response(strH, strH2);
    }

    public /* bridge */ /* synthetic */ xk getConfigExtractor() {
        return xk.e;
    }

    @Override // defpackage.yk
    public /* bridge */ /* synthetic */ h67 getFailParser() {
        return oa2.a;
    }

    @Override // defpackage.yk
    public h67 getOkParser() {
        return PARSER;
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ int getPriority() {
        return 16;
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ kl getScope() {
        return kl.o;
    }

    @Override // defpackage.yk
    public /* bridge */ /* synthetic */ ll getScopeAfter() {
        return ll.a;
    }

    @Override // defpackage.fl
    public Uri getUri() {
        return sl.a("vchat.getAnonymTokenByLink");
    }

    @Override // defpackage.b0
    public void populateParams(el elVar) {
        elVar.b(ApiProtocol.PARAM_JOIN_LINK, this.joinLink);
        elVar.b("anonymName", this.name);
    }

    @Override // defpackage.fl
    public /* bridge */ /* synthetic */ boolean shouldGzip() {
        return false;
    }

    public /* bridge */ /* synthetic */ boolean shouldReport() {
        return true;
    }

    public GetAnonymTokenByLinkRequest(String str) {
        this(str, null);
    }
}
