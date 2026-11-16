package com.minecraft.core.bungee.service.task;

import com.minecraft.core.Constant;
import com.minecraft.core.Core;
import com.minecraft.core.bungee.event.list.update.UpdateEvent;
import com.minecraft.core.server.type.ServerType;
import com.minecraft.core.util.Util;

import java.util.Arrays;
import java.util.List;

public class UpdateTask implements Runnable {

    private final List<String> customMessages = Arrays.asList(
            "§fFicou alguém usando trapaças? Utilize §c/report <nick> <motivo>§f!",
            "§c* A aliança com outros jogadores sem ser do próprio time é proibida e resultará em punição.",
            "§fQuer ter vantagens exclusivas no servidor? Acesse nossa loja: §9" + Constant.SERVER_STORE,
            "§fVenha fazer parte da nossa comunidade! Acesse nosso Discord: §9" + Constant.SERVER_DISCORD,
            "§fAltere sua experiência de jogo utilizando §a/prefs§f.",
            "§fQuer fazer parte da equipe §6STYLE§f? Envie sua aplicação no nosso Discord: §9" + Constant.SERVER_DISCORD,
            "§fFique por dentro de tudo: novidades, eventos e sorteios em §9" + Constant.SERVER_TIKTOK,
            "§fJogar sozinho é chato! Chame seus amigos com §a/party §fe joguem juntos."
    );

    private final int messageSize = customMessages.size();
    private final int delay = 120;
    private int cleanupCounter = 0;
    int time = delay, index = 0;

    @Override
    public void run() {
        new UpdateEvent().call();
        cleanupCounter++;
        int cleanupInterval = 10;
        if (cleanupCounter >= cleanupInterval) {
            cleanupCounter = 0;
            Core.getServerData().cleanupDeadServers();
        }

        time--;

        if (time == 0) {
            Core.getAccountController()
                    .filter(account -> !account.inServer(ServerType.AUTH))
                    .forEach(account -> account.send(Constant.SERVER_PREFIX + Util.color(customMessages.get(index))));

            time = delay;
            index++;

            if (index >= messageSize)
                index = 0;
        }
    }
}
