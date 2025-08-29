package gospelWeb.service;

import gospelWeb.model.Topic;
import gospelWeb.model.Prayer;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Service
public class SalvationService {

    private final List<Topic> topics = Arrays.asList(
        new Topic(
            "salvation",
            "구원이란 무엇인가?",
            "✝️",
            "\"하나님이 세상을 이처럼 사랑하사 독생자를 주셨으니 이는 그를 믿는 자마다 멸망하지 않고 영생을 얻게 하려 하심이라\" (요한복음 3:16)",
            "구원은 하나님께서 인간에게 주시는 가장 큰 선물입니다. 우리의 죄로 인해 하나님과 멀어진 관계를 예수 그리스도의 십자가 희생을 통해 회복하는 것입니다.",
            Arrays.asList(
                "하나님의 사랑으로 시작된 구원",
                "예수 그리스도의 십자가 희생",
                "믿음으로 받는 은혜",
                "영원한 생명의 약속"
            )
        ),
        new Topic(
            "jesus",
            "예수님은 누구신가?",
            "❤️",
            "\"예수께서 이르시되 내가 곧 길이요 진리요 생명이니 나로 말미암지 않고는 아버지께로 올 자가 없느니라\" (요한복음 14:6)",
            "예수님은 참 하나님이시며 참 인간이십니다. 우리를 구원하시기 위해 이 땅에 오신 구세주이시며, 하나님과 인간 사이의 유일한 중보자이십니다.",
            Arrays.asList(
                "하나님의 독생자",
                "죄 없으신 완전한 분",
                "십자가에서 우리 죄를 담당하신 분",
                "부활하신 영원한 왕"
            )
        ),
        new Topic(
            "grace",
            "은혜로 받는 구원",
            "⭐",
            "\"너희는 그 은혜에 의하여 믿음으로 말미암아 구원을 받았으니 이것은 너희에게서 난 것이 아니요 하나님의 선물이라\" (에베소서 2:8)",
            "구원은 우리의 행위나 노력으로 얻는 것이 아니라, 하나님의 은혜로 받는 선물입니다. 오직 예수 그리스도를 믿는 믿음으로만 구원받을 수 있습니다.",
            Arrays.asList(
                "행위가 아닌 믿음으로",
                "하나님의 일방적인 은혜",
                "값없이 주시는 선물",
                "영원히 변하지 않는 보장"
            )
        ),
        new Topic(
            "newlife",
            "구원받은 후의 새로운 삶",
            "📖",
            "\"그런즉 누구든지 그리스도 안에 있으면 새로운 피조물이라 이전 것은 지나갔으니 보라 새 것이 되었도다\" (고린도후서 5:17)",
            "구원받은 성도는 성령의 인도하심을 받아 하나님을 기쁘시게 하는 새로운 삶을 살아갑니다. 이는 감사의 표현이며 하나님 나라의 증인으로 살아가는 것입니다.",
            Arrays.asList(
                "성령의 인도하심을 받는 삶",
                "말씀 중심의 삶",
                "기도와 예배의 삶",
                "이웃을 사랑하는 삶"
            )
        )
    );

    private final List<Prayer> prayers = Arrays.asList(
        new Prayer(
            "구원의 기도",
            "하나님 아버지, 저는 죄인임을 고백합니다. 예수 그리스도께서 저의 죄를 위해 십자가에서 죽으시고 부활하셨음을 믿습니다. 예수님을 저의 구주로 영접합니다. 아멘."
        ),
        new Prayer(
            "감사의 기도",
            "하나님 아버지, 저를 구원해 주시고 새로운 생명을 주심에 감사드립니다. 매일 주님과 함께 걸어가며 주님의 뜻대로 살아가게 하소서. 아멘."
        )
    );

    public List<Topic> getAllTopics() {
        return topics;
    }

    public Optional<Topic> getTopicById(String id) {
        return topics.stream()
                .filter(topic -> topic.getId().equals(id))
                .findFirst();
    }

    public List<Prayer> getAllPrayers() {
        return prayers;
    }
}
