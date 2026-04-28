# java版的ReAct4j多工具智能助理

## 使用接口
* DeepSeek
* 千帆

## 使用技术
* Java 17
* LangChain4j
* DeepSeek API
* Maven
* HTTP/REST

## 功能
* 集成计算器
* 网络搜索
* 百度百科

## 调用流程
用户 POST /api/chat { "10*10等于多少" } </br>
↓ </br>
AgentController.chat() </br>
↓ </br>
ReActAgentServiceImpl.chat() </br>
↓ </br>
ChatClient 调用DeepSeek推理 → 决定调用哪个工具 </br>
↓ </br>
├─ 需要计算 → calculator() </br>
├─ 需要搜索 → webSearch() </br>
└─ 需要百科 → baike() </br>
↓ </br>
返回答案给用户